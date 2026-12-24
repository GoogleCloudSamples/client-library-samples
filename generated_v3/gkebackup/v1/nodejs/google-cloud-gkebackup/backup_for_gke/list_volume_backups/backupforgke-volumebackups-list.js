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

// [START gkebackup_v1_backupforgke_volumebackups_list]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Lists VolumeBackups for a given Backup in Backup for GKE.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupPlanId - ID of the BackupPlan (for example, 'example-backupplan-id')
 * @param {string} backupId - ID of the Backup (for example, 'example-backup-id')
 */
async function listVolumeBackups(projectId, locationId, backupPlanId, backupId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/backupPlans/${backupPlanId}/backups/${backupId}`;

    const request = {
      parent,
    };

    const [volumeBackups] = await client.listVolumeBackups(request);

    console.log(`Volume Backups found: ${volumeBackups.length}`);
    for (const volumeBackup of volumeBackups) {
      console.log(`Volume Backup: ${volumeBackup.name}`);
      console.log(`  State: ${volumeBackup.state}`);
      console.log(`  Format: ${volumeBackup.format}`);
      console.log(`  Storage Bytes: ${volumeBackup.storageBytes}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: specified backup not found (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied while accessing backups (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    } else {
      console.error(`error: failed to list volume backups (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listVolumeBackups };
// [END gkebackup_v1_backupforgke_volumebackups_list]