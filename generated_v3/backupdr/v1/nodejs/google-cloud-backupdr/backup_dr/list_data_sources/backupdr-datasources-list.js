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

// [START backupdr_v1_backupdr_datasources_list]

const {BackupDRClient} = require('@google-cloud/backupdr');
const {status} = require('@grpc/grpc-js');

const client = new BackupDRClient();

/**
 * Lists data sources in a backup vault.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the backup vault is located (for example, 'us-central1').
 * @param {string} backupVaultId - The ID of the BackupVault to list data sources for.
 */
async function listDataSources(projectId, locationId, backupVaultId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/backupVaults/${backupVaultId}`;
    const [dataSources] = await client.listDataSources({parent});

    if (!dataSources || dataSources.length === 0) {
      console.log('No data sources found.');
      return;
    }

    for (const dataSource of dataSources) {
      console.log(`Data source: ${dataSource.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDataSources request failed for backup vault ${backupVaultId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END backupdr_v1_backupdr_datasources_list]

module.exports = { listDataSources };