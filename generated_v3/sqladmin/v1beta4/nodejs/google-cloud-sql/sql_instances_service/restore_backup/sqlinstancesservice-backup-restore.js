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

// [START sqladmin_v1beta4_sqlinstancesservice_restore_backup]
'use strict';

const {SqlInstancesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Restores a backup to a Cloud SQL instance and waits for the operation to complete.
 *
 * @param {string} projectId - Project ID of the project that contains the Cloud SQL instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 * @param {string} backupId - The ID or UID of the Cloud SQL backup to restore from.
 */
async function restoreBackup(projectId, instanceId, backupId) {
  try {
    const body = {
      backup: `projects/${projectId}/backups/${backupId}`,
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    let [operation] = await client.restoreBackup(request);
    console.log(`Restore backup operation initiated: ${operation.name}`);

    // Poll until the restore operation finishes
    while (operation.status !== 'DONE' && operation.status !== 3 && !operation.error) {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [operation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (operation.error) {
      throw new Error(`Restore backup operation failed: ${JSON.stringify(operation.error)}`);
    }

    console.log(`Backup restored successfully to instance: ${instanceId}`);
  } catch (err) {
    console.error(`error: failed to restore backup ${backupId} for instance ${instanceId} in project ${projectId} (code=${err.code}): ${err.message}`);
    throw err;
  }
}

module.exports = { restoreBackup };
// [END sqladmin_v1beta4_sqlinstancesservice_restore_backup]