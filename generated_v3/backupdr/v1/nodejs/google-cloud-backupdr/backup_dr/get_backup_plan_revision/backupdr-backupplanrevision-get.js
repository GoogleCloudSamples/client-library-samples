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

// [START backupdr_v1_backupdr_backupplanrevision_get]
'use strict';

const {BackupDRClient} = require('@google-cloud/backupdr');
const {status} = require('@grpc/grpc-js');

const client = new BackupDRClient();

/**
 * Retrieves a specific backup plan revision.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupPlanId - The ID of the BackupPlan (for example, 'example-backup-plan')
 * @param {string} revisionId - Server-generated identifier of the BackupPlanRevision (for example, 'v0', 'v1').
 */
async function getBackupPlanRevision(projectId, locationId, backupPlanId, revisionId) {
  const name = `projects/${projectId}/locations/${locationId}/backupPlans/${backupPlanId}/revisions/${revisionId}`;

  try {
    const [revision] = await client.getBackupPlanRevision({name});
    console.log(`Retrieved backup plan revision: ${revision.name}`);
    return revision;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Backup plan revision not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing backup plan revision: ${err.message}`);
    } else {
      console.error(`API error retrieving backup plan revision: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackupPlanRevision };
// [END backupdr_v1_backupdr_backupplanrevision_get]