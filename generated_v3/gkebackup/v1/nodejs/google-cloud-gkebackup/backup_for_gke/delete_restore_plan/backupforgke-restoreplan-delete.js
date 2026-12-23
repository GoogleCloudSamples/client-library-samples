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

// [START gkebackup_v1_backupforgke_restoreplan_delete]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Deletes a restore plan.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} restorePlanId - The client-provided short name of the RestorePlan to delete (for example, 'example-restoreplan-id').
 */
async function deleteRestorePlan(projectId, locationId, restorePlanId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}`;

    // Initiates the long-running operation to delete the restore plan
    const [operation] = await client.deleteRestorePlan({name});
    console.log(`Deletion initiated for restore plan: ${name}`);

    // Waits for the operation to complete
    await operation.promise();
    console.log(`Deleted restore plan: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: restore plan not found for project=${projectId} location=${locationId} restorePlanId=${restorePlanId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: restore plan cannot be deleted due to precondition failure for project=${projectId} location=${locationId} restorePlanId=${restorePlanId}: ${err.message}`);
    } else {
      console.error(`error: failed to delete restore plan for project=${projectId} location=${locationId} restorePlanId=${restorePlanId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteRestorePlan };
// [END gkebackup_v1_backupforgke_restoreplan_delete]