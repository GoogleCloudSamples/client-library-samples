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

// [START backupdr_v1_backupdr_fetch_backups_for_resource_type]

const {BackupDRClient} = require('@google-cloud/backupdr');
const {status} = require('@grpc/grpc-js');

const client = new BackupDRClient();

/**
 * Use the fetchBackupsForResourceType method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the backup vault and data source are located.
 * @param {string} backupVaultId - The ID of the BackupVault.
 * @param {string} datasourceId - The ID of the DataSource.
 */
async function fetchBackupsForResourceType(projectId, locationId, backupVaultId, datasourceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/backupVaults/${backupVaultId}/dataSources/${datasourceId}`;
    const resourceType = 'compute.googleapis.com/Instance';

    const request = {
      parent,
      resourceType,
    };

    const [backups] = await client.fetchBackupsForResourceType(request);

    console.log(`Fetched ${backups.length} backup(s) for resource type ${resourceType}:`);
    for (const backup of backups) {
      console.log(`Backup: ${backup.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: FetchBackupsForResourceType request failed for data source ${datasourceId} in backup vault ${backupVaultId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END backupdr_v1_backupdr_fetch_backups_for_resource_type]

module.exports = { fetchBackupsForResourceType };