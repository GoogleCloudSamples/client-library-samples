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

// [START backupdr_v1_backupdr_backup_delete]
'use strict';

const {BackupDRClient} = require('@google-cloud/backupdr');
const {status} = require('@grpc/grpc-js');

const client = new BackupDRClient();

/**
 * Deletes a Backup and DR backup.
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the backup.
 * @param {string} locationId - The Google Cloud region where the backup vault and backup reside.
 * @param {string} backupVaultId - The caller-chosen ID of the backup vault containing the backup.
 * @param {string} dataSourceId - The server-generated ID of the data source under which the backup is stored.
 * @param {string} backupId - The server-generated ID of the backup to delete.
 */
async function deleteBackup(projectId, locationId, backupVaultId, dataSourceId, backupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupVaults/${backupVaultId}/dataSources/${dataSourceId}/backups/${backupId}`;
    const request = {
      name,
    };

    const [operation] = await client.deleteBackup(request);
    await operation.promise();

    console.log(`Deleted backup: ${name}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, backupVaultId=${backupVaultId}, dataSourceId=${dataSourceId}, backupId=${backupId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: backup not found (${context}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: backup deletion prevented by active lock or retention policy (${context}): ${err.message}`);
    } else {
      console.error(`error: failed to delete backup (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteBackup };
// [END backupdr_v1_backupdr_backup_delete]