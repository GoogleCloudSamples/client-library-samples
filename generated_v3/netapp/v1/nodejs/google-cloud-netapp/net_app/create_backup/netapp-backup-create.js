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

// [START netapp_v1_netapp_backup_create]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Creates a backup of a NetApp volume in a backup vault.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} backupVaultId - The ID of the BackupVault (for example, 'example-backupvault-id').
 * @param {string} backupId - The caller-chosen ID for the backup. Must contain only letters, numbers, and hyphens, start with a letter, end with a letter or number, and be at most 63 characters.
 * @param {string} sourceVolumeId - The ID of the existing NetApp volume to back up (for example, 'example-volume-id').
 */
async function createBackup(projectId, locationId, backupVaultId, backupId, sourceVolumeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/backupVaults/${backupVaultId}`;
    const backup = {
      sourceVolume: `projects/${projectId}/locations/${locationId}/volumes/${sourceVolumeId}`,
    };

    const [operation] = await client.createBackup({
      parent,
      backupId,
      backup,
    });

    const [response] = await operation.promise();
    console.log(`Created backup: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: backup already exists (projectId=${projectId}, locationId=${locationId}, backupVaultId=${backupVaultId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, backupVaultId=${backupVaultId}, sourceVolumeId=${sourceVolumeId}): ${err.message}`);
    } else {
      console.error(`error: createBackup failed (projectId=${projectId}, locationId=${locationId}, backupVaultId=${backupVaultId}, backupId=${backupId}, sourceVolumeId=${sourceVolumeId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { createBackup };
// [END netapp_v1_netapp_backup_create]