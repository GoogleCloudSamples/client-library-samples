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

// [START alloydb_v1beta_alloydbadmin_backup_update]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Updates the description of an existing AlloyDB backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the backup is located, for example 'us-central1'.
 * @param {string} backupId - The identifier of the backup to update.
 */
async function updateBackup(projectId, locationId, backupId) {
  try {
    const backup = {
      name: `projects/${projectId}/locations/${locationId}/backups/${backupId}`,
      description: 'Updated backup description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      backup,
      updateMask,
    };

    // Initiate the long-running operation to update the backup
    const [operation] = await client.updateBackup(request);

    // Wait for the long-running operation to finish
    const [response] = await operation.promise();

    console.log(`Updated backup: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    console.error(`error: failed to update backup ${backupId} in project ${projectId}, location ${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { updateBackup };
// [END alloydb_v1beta_alloydbadmin_backup_update]