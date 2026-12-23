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

// [START sqladmin_v1_sqlbackupsservice_backup_delete]
'use strict';

const {SqlBackupsServiceClient} = require('@google-cloud/sql').v1;
const {status} = require('@grpc/grpc-js');

const client = new SqlBackupsServiceClient({fallback: true});

/**
 * Deletes a Cloud SQL backup.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} backupId - The server-generated ID of the Cloud SQL backup to delete (for example, '1712345678901'). Read this identifier from an existing backup resource via ListBackups or GetBackup.
 */
async function deleteBackup(projectId, backupId) {
  try {
    const name = `projects/${projectId}/backups/${backupId}`;

    const request = {
      name,
    };

    const [operation] = await client.deleteBackup(request);
    console.log(`Backup deletion initiated for ${name}`);
    console.log(`Operation name: ${operation.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Backup resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to delete backup: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteBackup };
// [END sqladmin_v1_sqlbackupsservice_backup_delete]