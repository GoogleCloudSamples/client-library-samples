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

// [START gkebackup_v1_backupforgke_volumerestore_get]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');

/**
 * Retrieves details of an existing VolumeRestore resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the RestorePlan and Restore reside (for example, 'us-central1').
 * @param {string} restorePlanId - The identifier of the RestorePlan.
 * @param {string} restoreId - The identifier of the Restore.
 * @param {string} volumeRestoreId - The server-generated ID of the VolumeRestore.
 */
async function getVolumeRestore(projectId, locationId, restorePlanId, restoreId, volumeRestoreId) {
  const client = new BackupForGKEClient();
  const name = `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}/restores/${restoreId}/volumeRestores/${volumeRestoreId}`;

  try {
    const [volumeRestore] = await client.getVolumeRestore({
      name,
    });

    const createTime = volumeRestore.createTime && volumeRestore.createTime.seconds
      ? new Date(Number(volumeRestore.createTime.seconds) * 1000).toISOString()
      : 'N/A';

    console.log(`Resource ID: ${volumeRestore.name}`);
    console.log(`Creation Date: ${createTime}`);
    console.log(`State: ${volumeRestore.state ?? 'N/A'}`);
    console.log(`Volume Backup: ${volumeRestore.volumeBackup ?? 'N/A'}`);
    console.log(`Volume Type: ${volumeRestore.volumeType ?? 'N/A'}`);
  } catch (err) {
    console.error(`error: failed to get VolumeRestore (project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}, restore=${restoreId}, volumeRestore=${volumeRestoreId}): ${err.message}`);
    throw err;
  }
}

module.exports = { getVolumeRestore };
// [END gkebackup_v1_backupforgke_volumerestore_get]