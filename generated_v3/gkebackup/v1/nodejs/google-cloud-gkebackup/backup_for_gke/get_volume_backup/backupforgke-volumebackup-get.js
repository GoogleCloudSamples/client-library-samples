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

// [START gkebackup_v1_backupforgke_volumebackup_get]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Retrieves details of a Backup for GKE volume backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located.
 * @param {string} backupPlanId - The client-assigned short name/ID of the BackupPlan.
 * @param {string} backupId - The client-assigned short name/ID of the Backup.
 * @param {string} volumeBackupId - The server-generated ID (UUID) of the VolumeBackup.
 */
async function getVolumeBackup(projectId, locationId, backupPlanId, backupId, volumeBackupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupPlans/${backupPlanId}/backups/${backupId}/volumeBackups/${volumeBackupId}`;

    const request = {
      name,
    };

    const [response] = await client.getVolumeBackup(request);

    console.log(`Volume Backup Name: ${response.name}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    console.log(`Format: ${response.format}`);
    console.log(`State: ${response.state}`);
    console.log(`Storage Bytes: ${response.storageBytes}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: volume backup not found (project=${projectId}, location=${locationId}, backupPlan=${backupPlanId}, backup=${backupId}, volumeBackup=${volumeBackupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing volume backup (project=${projectId}, location=${locationId}, backupPlan=${backupPlanId}, backup=${backupId}, volumeBackup=${volumeBackupId}): ${err.message}`);
    } else {
      console.error(`error: failed to get volume backup (project=${projectId}, location=${locationId}, backupPlan=${backupPlanId}, backup=${backupId}, volumeBackup=${volumeBackupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getVolumeBackup };
// [END gkebackup_v1_backupforgke_volumebackup_get]