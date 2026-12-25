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

// [START netapp_v1_netapp_kmsconfig_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Updates an existing Cloud NetApp KMS configuration.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the KMS config.
 * @param {string} locationId - The Google Cloud region where the KMS config is located (for example, 'us-central1').
 * @param {string} kmsConfigId - The identifier of the KMS config resource to update.
 */
async function updateKmsConfig(projectId, locationId, kmsConfigId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const kmsConfig = {
      name: `projects/${projectId}/locations/${locationId}/kmsConfigs/${kmsConfigId}`,
      description: 'Updated description for KMS config',
    };

    // Initiate the long-running update operation
    const [operation] = await client.updateKmsConfig({
      updateMask,
      kmsConfig,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Updated KMS config: ${response.name}`);
    console.log(`State: ${response.state}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: KMS config not found (project=${projectId}, location=${locationId}, kmsConfig=${kmsConfigId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, kmsConfig=${kmsConfigId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (project=${projectId}, location=${locationId}, kmsConfig=${kmsConfigId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error code ${err.code} (project=${projectId}, location=${locationId}, kmsConfig=${kmsConfigId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error updating KMS config (project=${projectId}, location=${locationId}, kmsConfig=${kmsConfigId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { updateKmsConfig };
// [END netapp_v1_netapp_kmsconfig_update]