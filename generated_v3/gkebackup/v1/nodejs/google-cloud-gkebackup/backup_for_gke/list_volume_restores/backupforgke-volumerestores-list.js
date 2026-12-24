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

// [START gkebackup_v1_backupforgke_volumerestores_list]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Lists volume restores for a GKE Backup restore resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} restorePlanId - The client-assigned ID of the RestorePlan (for example, 'example-restoreplan-id').
 * @param {string} restoreId - The client-assigned ID of the Restore (for example, 'example-restore-id').
 */
async function listVolumeRestores(projectId, locationId, restorePlanId, restoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}/restores/${restoreId}`;

    const [volumeRestores] = await client.listVolumeRestores({
      parent,
    });

    console.log(`Found ${volumeRestores.length} volume restore(s) for restore ${restoreId}.`);
    for (const volumeRestore of volumeRestores) {
      console.log(`Volume Restore: ${volumeRestore.name}`);
      console.log(`  State: ${volumeRestore.state}`);
      console.log(`  Volume Backup: ${volumeRestore.volumeBackup}`);
    }
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}, restoreId=${restoreId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Restore resource not found (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing restore resource (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else {
      console.error(`error: API operation failed (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listVolumeRestores };
// [END gkebackup_v1_backupforgke_volumerestores_list]