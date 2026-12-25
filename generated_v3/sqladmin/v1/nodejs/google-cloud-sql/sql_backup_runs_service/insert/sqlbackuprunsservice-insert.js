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

// [START sqladmin_v1_sqlbackuprunsservice_insert]
'use strict';

const {SqlBackupRunsServiceClient} = require('@google-cloud/sql');

const client = new SqlBackupRunsServiceClient({fallback: 'rest'});

/**
 * Creates an on-demand backup run for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function insert(projectId, instanceId) {
  try {
    const backupRun = {
      description: 'Manual on-demand backup',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body: backupRun,
    };

    const [operation] = await client.insert(request);
    console.log(`Backup run operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(`error: failed to create backup run for project=${projectId} instance=${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1_sqlbackuprunsservice_insert]