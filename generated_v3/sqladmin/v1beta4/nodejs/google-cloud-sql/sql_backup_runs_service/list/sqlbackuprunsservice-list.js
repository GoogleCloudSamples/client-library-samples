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

// [START sqladmin_v1beta4_sqlbackuprunsservice_list]
'use strict';

const {v1beta4} = require('@google-cloud/sql');

const client = new v1beta4.SqlBackupRunsServiceClient({fallback: true});

/**
 * Lists backup runs for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID, or "-" to list backup runs across all instances in the project.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.list(request);
    const backupRuns = Array.isArray(response) ? response : (response.items || []);

    if (backupRuns.length === 0) {
      console.log(`No backup runs found for instance: ${instanceId}`);
      return;
    }

    for (const backupRun of backupRuns) {
      console.log(`Backup Run ID: ${backupRun.id}`);
      const createdSeconds = backupRun.enqueuedTime && backupRun.enqueuedTime.seconds;
      if (createdSeconds !== undefined && createdSeconds !== null) {
        console.log(`Creation Date: ${new Date(Number(createdSeconds) * 1000).toISOString()}`);
      }
      if (backupRun.instance) {
        console.log(`Instance: ${backupRun.instance}`);
      }
      if (backupRun.status !== undefined) {
        console.log(`Status: ${backupRun.status}`);
      }
      if (backupRun.type !== undefined) {
        console.log(`Type: ${backupRun.type}`);
      }
    }
  } catch (err) {
    console.error(`error: failed to list backup runs for project=${projectId}, instance=${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1beta4_sqlbackuprunsservice_list]