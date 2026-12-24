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

// [START netapp_v1_netapp_backup_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Updates the description of a Cloud NetApp backup.
 *
 * @param {string} projectId - The Google Cloud project ID containing the backup.
 * @param {string} locationId - The NetApp location or region (for example, 'us-central1').
 * @param {string} backupVaultId - The ID of the backup vault containing the backup.
 * @param {string} backupId - The ID of the backup to update.
 */
async function updateBackup(projectId, locationId, backupVaultId, backupId) {
  try {
    const backup = {
      name: `projects/${projectId}/locations/${locationId}/backupVaults/${backupVaultId}/backups/${backupId}`,
      description: 'Updated backup description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateBackup({
      backup,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Backup updated successfully: ${response.name}`);
    console.log(`Updated description: ${response.description}`);
  } catch (err) {
    console.error(
      `error: failed to update backup ${backupId} in vault ${backupVaultId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateBackup };
// [END netapp_v1_netapp_backup_update]