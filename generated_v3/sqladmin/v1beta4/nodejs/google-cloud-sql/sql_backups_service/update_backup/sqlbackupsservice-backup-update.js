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

// [START sqladmin_v1beta4_sqlbackupsservice_backup_update]
'use strict';

const {v1beta4} = require('@google-cloud/sql');

const client = new v1beta4.SqlBackupsServiceClient({fallback: true});

/**
 * Updates the description of an existing Cloud SQL final backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} backupId - The server-generated ID of the final backup to update.
 */
async function updateBackup(projectId, backupId) {
  try {
    // Construct the backup resource targeting an existing final backup
    const backup = {
      name: `projects/${projectId}/backups/${backupId}`,
      description: 'Updated backup description',
    };
    // Specify the mask identifying which fields to overwrite
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      backup,
      updateMask,
    };

    const [operation] = await client.updateBackup(request);
    console.log(`Update backup operation initiated: ${operation.name}`);
  } catch (err) {
    console.error(`error: Failed to update backup ${backupId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { updateBackup };
// [END sqladmin_v1beta4_sqlbackupsservice_backup_update]