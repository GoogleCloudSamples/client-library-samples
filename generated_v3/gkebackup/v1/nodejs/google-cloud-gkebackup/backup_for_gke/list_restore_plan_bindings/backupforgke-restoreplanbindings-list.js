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

// [START gkebackup_v1_backupforgke_restoreplanbindings_list]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Lists restore plan bindings for a restore channel.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the RestoreChannel resides (for example, 'us-central1').
 * @param {string} restoreChannelId - The ID of the target RestoreChannel.
 */
async function listRestorePlanBindings(projectId, locationId, restoreChannelId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/restoreChannels/${restoreChannelId}`;

    const request = {
      parent,
    };

    const [restorePlanBindings] = await client.listRestorePlanBindings(request);

    if (restorePlanBindings.length === 0) {
      console.log(`No restore plan bindings found in restore channel ${restoreChannelId}.`);
    } else {
      for (const binding of restorePlanBindings) {
        console.log(`Restore plan binding: ${binding.name}`);
        if (binding.backupPlan) {
          console.log(`  Backup plan: ${binding.backupPlan}`);
        }
        if (binding.restorePlan) {
          console.log(`  Restore plan: ${binding.restorePlan}`);
        }
        if (binding.uid) {
          console.log(`  UID: ${binding.uid}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: RestoreChannel not found for project=${projectId}, location=${locationId}, restoreChannelId=${restoreChannelId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, restoreChannelId=${restoreChannelId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project=${projectId}, location=${locationId}, restoreChannelId=${restoreChannelId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list restore plan bindings for project=${projectId}, location=${locationId}, restoreChannelId=${restoreChannelId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listRestorePlanBindings };
// [END gkebackup_v1_backupforgke_restoreplanbindings_list]