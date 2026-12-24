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

// [START sqladmin_v1_sqlbackuprunsservice_get]
'use strict';

const {SqlBackupRunsServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlBackupRunsServiceClient({fallback: true});

/**
 * Retrieves a specific backup run resource for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The caller-chosen Cloud SQL instance identifier, excluding the project ID.
 * @param {string} backupRunId - The server-generated ID of the backup run. Obtain this ID by listing backup runs for the instance.
 */
async function get(projectId, instanceId, backupRunId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      id: backupRunId,
    };

    const [backupRun] = await client.get(request);

    console.log(`Backup Run ID: ${backupRun.id}`);
    console.log(`Status: ${backupRun.status}`);
    console.log(`Type: ${backupRun.type}`);
    console.log(`Location: ${backupRun.location}`);

    return backupRun;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Backup run not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`API error occurred: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1_sqlbackuprunsservice_get]