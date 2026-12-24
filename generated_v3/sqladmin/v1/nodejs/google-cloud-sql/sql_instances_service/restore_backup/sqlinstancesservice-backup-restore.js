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

// [START sqladmin_v1_sqlinstancesservice_restore_backup]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Restores a backup to a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID of the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID to restore the backup to.
 * @param {string} backupId - The ID of the Cloud SQL backup to restore from.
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

    const [operation] = await client.restoreBackup(request);
    console.log(`Backup restore operation initiated: ${operation.name}`);
  } catch (err) {
    console.error(
      `error: failed to restore backup for project=${projectId}, instance=${instanceId}, backup=${backupId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { restoreBackup };
// [END sqladmin_v1_sqlinstancesservice_restore_backup]