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

// [START sqladmin_v1beta4_sqlbackupsservice_backup_get]
'use strict';

const {SqlBackupsServiceClient} = require('@google-cloud/sql').v1beta4;
const {status} = require('@grpc/grpc-js');

const client = new SqlBackupsServiceClient({fallback: true});

/**
 * Retrieves details of a specific Cloud SQL backup.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} backupId - The server-generated ID of the backup (for example, 'example-backup-id').
 */
async function getBackup(projectId, backupId) {
  try {
    const name = `projects/${projectId}/backups/${backupId}`;
    const request = {
      name,
    };

    const [backup] = await client.getBackup(request);

    console.log(`Backup Name: ${backup.name}`);
    console.log(`Backup State: ${backup.state}`);
    console.log(`Backup Type: ${backup.type}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Backup not found for project ${projectId}, backup ${backupId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project ${projectId}, backup ${backupId}: ${err.message}`);
    } else {
      console.error(`error: Failed to get backup for project ${projectId}, backup ${backupId} (code ${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackup };
// [END sqladmin_v1beta4_sqlbackupsservice_backup_get]