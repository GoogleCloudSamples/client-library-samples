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

// [START gkebackup_v1_backupforgke_restoreplan_update]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Updates an existing RestorePlan.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the RestorePlan (for example, 'us-central1').
 * @param {string} restorePlanId - The client-provided short identifier of the RestorePlan to update.
 */
async function updateRestorePlan(projectId, locationId, restorePlanId) {
  try {
    const restorePlan = {
      name: `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}`,
      description: 'Updated description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateRestorePlan({
      restorePlan,
      updateMask,
    });

    const [response] = await operation.promise();

    console.log(`Updated RestorePlan: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: RestorePlan not found (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update RestorePlan (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateRestorePlan };
// [END gkebackup_v1_backupforgke_restoreplan_update]