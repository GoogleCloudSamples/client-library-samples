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

// [START gkebackup_v1_backupforgke_restoreplan_get]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Retrieves details of an existing RestorePlan.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the RestorePlan.
 * @param {string} locationId - The Google Cloud region where the RestorePlan is located (for example, 'us-central1').
 * @param {string} restorePlanId - The identifier of an existing RestorePlan (for example, 'example-restore-plan').
 */
async function getRestorePlan(projectId, locationId, restorePlanId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}`;

    const request = {
      name,
    };

    const [restorePlan] = await client.getRestorePlan(request);

    console.log(`Restore plan name: ${restorePlan.name}`);
    console.log(`Description: ${restorePlan.description}`);
    console.log(`Backup plan: ${restorePlan.backupPlan}`);
    console.log(`Cluster: ${restorePlan.cluster}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Restore plan not found (project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve restore plan (project=${projectId}, location=${locationId}, restorePlan=${restorePlanId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getRestorePlan };
// [END gkebackup_v1_backupforgke_restoreplan_get]