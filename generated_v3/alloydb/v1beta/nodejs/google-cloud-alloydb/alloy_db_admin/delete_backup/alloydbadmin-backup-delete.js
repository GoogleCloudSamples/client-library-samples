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

// [START alloydb_v1beta_alloydbadmin_backup_delete]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;

const client = new AlloyDBAdminClient();

/**
 * Deletes an AlloyDB backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the backup is located.
 * @param {string} backupId - The ID of the backup to delete.
 */
async function deleteBackup(projectId, locationId, backupId) {
  try {
    const name = client.backupPath(projectId, locationId, backupId);
    const request = {
      name,
    };

    const [operation] = await client.deleteBackup(request);
    await operation.promise();

    console.log(`Backup deleted: ${name}`);
  } catch (err) {
    console.error(
      `error: deleteBackup failed for project=${projectId} location=${locationId} backup=${backupId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteBackup };
// [END alloydb_v1beta_alloydbadmin_backup_delete]