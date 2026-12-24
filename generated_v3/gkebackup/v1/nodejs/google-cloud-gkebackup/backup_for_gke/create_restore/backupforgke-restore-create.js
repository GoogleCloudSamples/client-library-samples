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

// [START gkebackup_v1_backupforgke_restore_create]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Creates a Restore resource under a specified RestorePlan.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} restorePlanId - ID of the RestorePlan within which to create the Restore (for example, 'example-restoreplan-id'). Read from an existing RestorePlan.
 * @param {string} restoreId - Client-provided short name for the Restore resource (between 1 and 63 characters long, lowercase ASCII letters, numbers, and hyphens; start with letter, end with letter or number).
 * @param {string} backupId - Identifier or resource name of the source Backup from which to restore (for example, 'projects/example-project/locations/us-central1/backupPlans/example-backup-plan/backups/example-backup'). Read from an existing Backup (for example, ListBackups response).
 */
async function createRestore(projectId, locationId, restorePlanId, restoreId, backupId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/restorePlans/${restorePlanId}`;
    const restore = {
      backup: backupId,
      description: 'Restore created via Backup for GKE SDK',
    };

    // Initialize the restore creation operation
    const [operation] = await client.createRestore({
      parent,
      restore,
      restoreId,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Created restore: ${response.name}`);
    console.log(`Restore state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Restore already exists (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}, restoreId=${restoreId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Specified resource not found (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error [${err.code}] (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}, restoreId=${restoreId}): ${err.message}`);
    } else {
      console.error(`error: Error creating restore (projectId=${projectId}, locationId=${locationId}, restorePlanId=${restorePlanId}, restoreId=${restoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createRestore };
// [END gkebackup_v1_backupforgke_restore_create]