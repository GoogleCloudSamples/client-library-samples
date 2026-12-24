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

// [START gkebackup_v1_backupforgke_backupindexdownloadurl_get]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Retrieves the download URL for the index of a specified backup.
 *
 * @param {string} projectId - The Google Cloud project ID where the Backup resides.
 * @param {string} locationId - The Google Cloud region where the Backup is located (for example, 'us-central1').
 * @param {string} backupPlanId - The client-assigned ID of the BackupPlan containing the Backup (for example, 'example-backup-plan').
 * @param {string} backupId - The client-assigned ID of the Backup from which to retrieve the index download URL (for example, 'example-backup').
 */
async function getBackupIndexDownloadUrl(projectId, locationId, backupPlanId, backupId) {
  try {
    const backup = `projects/${projectId}/locations/${locationId}/backupPlans/${backupPlanId}/backups/${backupId}`;

    const request = {
      backup,
    };

    const [response] = await client.getBackupIndexDownloadUrl(request);
    console.log(`Backup index download URL: ${response.signedUrl}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Backup resource not found (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing backup (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    } else {
      console.error(`error: API call failed with status ${err.code} (projectId=${projectId}, locationId=${locationId}, backupPlanId=${backupPlanId}, backupId=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackupIndexDownloadUrl };
// [END gkebackup_v1_backupforgke_backupindexdownloadurl_get]