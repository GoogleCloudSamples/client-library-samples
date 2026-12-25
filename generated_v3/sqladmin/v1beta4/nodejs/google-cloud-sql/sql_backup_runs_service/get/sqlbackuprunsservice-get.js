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

// [START sqladmin_v1beta4_sqlbackuprunsservice_get]
'use strict';

const {SqlBackupRunsServiceClient} = require('@google-cloud/sql');

const client = new SqlBackupRunsServiceClient({fallback: true});

/**
 * Retrieves information about a Cloud SQL backup run.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID.
 * @param {string} backupRunId - The server-generated integer ID of the backup run.
 */
async function get(projectId, instanceId, backupRunId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      id: backupRunId,
    };

    const [backupRun] = await client.get(request);

    const enqueuedTime = backupRun.enqueuedTime?.seconds
      ? new Date(Number(backupRun.enqueuedTime.seconds) * 1000).toISOString()
      : 'N/A';

    console.log(`Backup run ID: ${backupRun.id}`);
    console.log(`Enqueued time: ${enqueuedTime}`);
    console.log(`Status: ${backupRun.status}`);
    console.log(`Type: ${backupRun.type}`);
  } catch (err) {
    console.error(
      `error: failed to get backup run ${backupRunId} for instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1beta4_sqlbackuprunsservice_get]