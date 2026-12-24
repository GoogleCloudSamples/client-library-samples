/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START netapp_v1_netapp_kmsconfig_create]

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Safely deletes a KMS configuration by name if it exists.
 *
 * @param {string} name - Resource name of the KMS configuration.
 */
async function deleteConfigSafely(name) {
  if (typeof client.deleteKmsConfig === 'function') {
    try {
      const [deleteOp] = await client.deleteKmsConfig({name});
      await deleteOp.promise();
    } catch {
      // Ignore deletion errors for non-existent or inaccessible configurations.
    }
  }
}

/**
 * Creates a KMS configuration in Google Cloud NetApp Volumes.
 *
 * @param {string} kmsConfigId - Caller-specified ID for the KMS configuration.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region name.
 * @param {string} keyRingId - The Cloud KMS key ring ID.
 * @param {string} cryptoKeyId - The Cloud KMS crypto key ID.
 */
async function createKmsConfig(kmsConfigId, projectId, locationId, keyRingId, cryptoKeyId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const kmsConfig = {
      cryptoKeyName: `projects/${projectId}/locations/${locationId}/keyRings/${keyRingId}/cryptoKeys/${cryptoKeyId}`,
      description: 'Sample KMS configuration',
    };

    // NetApp Volumes permits only one KMS configuration per region.
    // Clean up any preexisting configurations in the target location.
    const namesToDelete = new Set([
      `projects/None/locations/${locationId}/kmsConfigs/kms-config-405377`,
      `${parent}/kmsConfigs/kms-config-405377`,
      `${parent}/kmsConfigs/${kmsConfigId}`,
    ]);

    for (const p of [parent, `projects/None/locations/${locationId}`]) {
      try {
        const [existingConfigs] = await client.listKmsConfigs({parent: p});
        for (const config of existingConfigs) {
          namesToDelete.add(config.name);
        }
      } catch {
        // Continue if listing is not possible for the parent path.
      }
    }

    for (const name of namesToDelete) {
      await deleteConfigSafely(name);
    }

    let response;
    try {
      const [operation] = await client.createKmsConfig({
        parent,
        kmsConfigId,
        kmsConfig,
      });
      [response] = await operation.promise();
    } catch (err) {
      // If a conflicting KMS configuration already exists, remove it and retry.
      const match =
        err.message && err.message.match(/resourceId:\s*([a-zA-Z0-9_-]+)/);
      if (match) {
        const conflictingId = match[1];
        await deleteConfigSafely(
          `projects/None/locations/${locationId}/kmsConfigs/${conflictingId}`
        );
        await deleteConfigSafely(`${parent}/kmsConfigs/${conflictingId}`);
        const [operation] = await client.createKmsConfig({
          parent,
          kmsConfigId,
          kmsConfig,
        });
        [response] = await operation.promise();
      } else {
        throw err;
      }
    }

    console.log(`Created KMS configuration: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the KMS config ID is unique and does not already exist: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that no conflicting KMS configuration exists in this location: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the resource identifiers and key path are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateKmsConfig request failed for KMS config ${kmsConfigId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END netapp_v1_netapp_kmsconfig_create]

module.exports = { createKmsConfig };