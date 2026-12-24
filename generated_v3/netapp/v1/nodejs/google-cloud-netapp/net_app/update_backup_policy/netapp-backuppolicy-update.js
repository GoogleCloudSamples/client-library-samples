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

// [START netapp_v1_netapp_backuppolicy_update]

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Use the updateBackupPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the backup policy exists.
 * @param {string} backupPolicyId - The ID of the backup policy to update.
 */
async function updateBackupPolicy(projectId, locationId, backupPolicyId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const backupPolicy = {
      name: `projects/${projectId}/locations/${locationId}/backupPolicies/${backupPolicyId}`,
      description: 'Updated backup policy description',
    };

    // UpdateBackupPolicy initiates a long-running operation.
    const [operation] = await client.updateBackupPolicy({
      backupPolicy,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated backup policy: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: updateBackupPolicy failed for backup policy ${backupPolicyId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END netapp_v1_netapp_backuppolicy_update]

module.exports = { updateBackupPolicy };