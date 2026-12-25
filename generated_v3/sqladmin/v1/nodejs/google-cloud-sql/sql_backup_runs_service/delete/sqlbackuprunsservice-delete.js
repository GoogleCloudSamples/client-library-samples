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

// [START sqladmin_v1_sqlbackuprunsservice_delete]
'use strict';

const {SqlBackupRunsServiceClient} = require('@google-cloud/sql');

const client = new SqlBackupRunsServiceClient({fallback: true});

/**
 * Deletes a backup run for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. This is a caller-chosen identifier and does not include the project ID.
 * @param {string} backupRunId - The ID of the backup run to delete. This is a server-generated integer identifier.
 */
async function deleteBackupRun(projectId, instanceId, backupRunId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      id: backupRunId,
    };

    const [operation] = await client.delete(request);
    console.log(`Backup run delete operation started: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to delete backup run ${backupRunId} for instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {
  deleteBackupRun,
  delete: deleteBackupRun,
};
// [END sqladmin_v1_sqlbackuprunsservice_delete]