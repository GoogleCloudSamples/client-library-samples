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

// [START sqladmin_v1_sqlbackuprunsservice_list]
'use strict';

const {SqlBackupRunsServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlBackupRunsServiceClient({fallback: true});

/**
 * Lists backup runs for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID, or '-' to list backup runs across all instances in the project.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.list(request);
    const backupRuns = response.items || [];

    if (backupRuns.length === 0) {
      console.log('No backup runs found.');
      return;
    }

    console.log(`Found ${backupRuns.length} backup run(s):`);
    for (const backupRun of backupRuns) {
      const startTime =
        backupRun.startTime && backupRun.startTime.seconds
          ? new Date(Number(backupRun.startTime.seconds) * 1000).toISOString()
          : 'N/A';
      console.log(
        `ID: ${backupRun.id}, Start Time: ${startTime}, Status: ${backupRun.status}, Type: ${backupRun.type}`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`Failed to list backup runs: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1_sqlbackuprunsservice_list]