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

// [START backupdr_v1_backupdr_backup_get]

const {BackupDRClient} = require('@google-cloud/backupdr');
const {status} = require('@grpc/grpc-js');

const client = new BackupDRClient();

/**
 * Use the getBackup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Backup and DR resources are located (for example, 'us-central1').
 * @param {string} backupVaultId - The ID of the BackupVault.
 * @param {string} dataSourceId - The ID of the DataSource.
 * @param {string} backupId - The server-generated ID of the Backup.
 */
async function getBackup(projectId, locationId, backupVaultId, dataSourceId, backupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupVaults/${backupVaultId}/dataSources/${dataSourceId}/backups/${backupId}`;
    const [backup] = await client.getBackup({name});

    console.log(`Retrieved backup: ${backup.name}`);
    return backup;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetBackup request failed for backup ${backupId} in data source ${dataSourceId}, backup vault ${backupVaultId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END backupdr_v1_backupdr_backup_get]

module.exports = { getBackup };