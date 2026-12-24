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

// [START gkebackup_v1_backupforgke_restores_list]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Lists restores for a given Backup for GKE restore plan.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the RestorePlan is located (for example, 'us-central1').
 * @param {string} restorePlanId - The client-assigned or existing ID of the RestorePlan.
 */
async function listRestores(projectId, locationId, restorePlanId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}`;
    const [restores] = await client.listRestores({parent});

    for (const restore of restores) {
      console.log(`Restore: ${restore.name}`);
      console.log(`State: ${restore.state}`);
      console.log(`Backup: ${restore.backup}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Restore plan not found for project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}: ${err.message}`);
    } else {
      console.error(`error: API call failed for project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listRestores };
// [END gkebackup_v1_backupforgke_restores_list]