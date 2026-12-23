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

// [START gkebackup_v1_backupforgke_backupplan_get]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Retrieves a BackupPlan in Backup for GKE.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the BackupPlan is located (for example, 'us-central1').
 * @param {string} backupPlanId - The ID of the BackupPlan to retrieve.
 */
async function getBackupPlan(projectId, locationId, backupPlanId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupPlans/${backupPlanId}`;
    const request = {
      name,
    };

    const [response] = await client.getBackupPlan(request);

    console.log(`Retrieved backup plan: ${response.name}`);
    console.log(`Cluster: ${response.cluster}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Backup plan not found (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}): ${err.message}`);
    } else {
      console.error(`error: API error retrieving backup plan (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackupPlan };
// [END gkebackup_v1_backupforgke_backupplan_get]