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

// [START sqladmin_v1_sqlbackupsservice_backup_update]
'use strict';

const {v1} = require('@google-cloud/sql');
const {SqlBackupsServiceClient} = v1;
const {status} = require('@grpc/grpc-js');

const client = new SqlBackupsServiceClient({fallback: true});

/**
 * Updates the description of an existing final Cloud SQL backup.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} backupId - Server-generated identifier of the final backup (for example, 'example-backup-id'). Retrieve from an existing final backup via ListBackups.
 */
async function updateBackup(projectId, backupId) {
  try {
    // Construct the backup resource with the updated description. UpdateBackup only supports final backups.
    const backup = {
      name: `projects/${projectId}/backups/${backupId}`,
      description: 'Updated backup description',
    };

    // Specify the fields to update to prevent unintentionally overwriting other attributes.
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      backup,
      updateMask,
    };

    const [operation] = await client.updateBackup(request);
    console.log(`Operation initiated: ${operation.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Backup not found (projectId=${projectId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Operation precondition failed (projectId=${projectId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: API error (code ${err.code}, projectId=${projectId}, backupId=${backupId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, backupId=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateBackup };
// [END sqladmin_v1_sqlbackupsservice_backup_update]