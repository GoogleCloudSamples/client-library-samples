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

// [START file_v1beta1_cloudfilestoremanager_backup_update]

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Use the updateBackup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Filestore backup.
 * @param {string} backupId - The Filestore backup ID. This is caller-chosen when creating the backup; must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function updateBackup(projectId, locationId, backupId) {
  try {
    const updateMask = {
      paths: ['description'],
    };

    const backup = {
      name: `projects/${projectId}/locations/${locationId}/backups/${backupId}`,
      description: 'Updated backup description',
    };

    const [operation] = await client.updateBackup({
      backup,
      updateMask,
    });

    const [response] = await operation.promise();

    console.log(`Updated backup: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateBackup request failed for backup ${backupId} in location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END file_v1beta1_cloudfilestoremanager_backup_update]

module.exports = { updateBackup };