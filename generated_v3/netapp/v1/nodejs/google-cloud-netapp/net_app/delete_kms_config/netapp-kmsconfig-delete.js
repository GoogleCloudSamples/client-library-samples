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

// [START netapp_v1_netapp_kmsconfig_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Deletes a Cloud NetApp Volumes KMS configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} kmsConfigId - The ID of the KMS config to delete. Must contain only letters, numbers, and hyphens, starting with a letter and ending with a letter or number (maximum 63 characters).
 */
async function deleteKmsConfig(projectId, locationId, kmsConfigId) {
  const name = client.kmsConfigPath(projectId, locationId, kmsConfigId);

  try {
    const [operation] = await client.deleteKmsConfig({
      name,
    });
    await operation.promise();
    console.log(`Deleted KMS config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: KMS config not found (projectId=${projectId}, locationId=${locationId}, kmsConfigId=${kmsConfigId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Cannot delete KMS config due to precondition failure (projectId=${projectId}, locationId=${locationId}, kmsConfigId=${kmsConfigId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete KMS config (projectId=${projectId}, locationId=${locationId}, kmsConfigId=${kmsConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteKmsConfig };
// [END netapp_v1_netapp_kmsconfig_delete]