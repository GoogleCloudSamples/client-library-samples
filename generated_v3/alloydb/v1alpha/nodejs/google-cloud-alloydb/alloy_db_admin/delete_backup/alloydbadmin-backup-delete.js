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

// [START alloydb_v1alpha_alloydbadmin_backup_delete]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Delete an AlloyDB backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the AlloyDB backup.
 * @param {string} backupId - The ID of the AlloyDB backup to delete.
 */
async function deleteBackup(projectId, locationId, backupId) {
  const name = `projects/${projectId}/locations/${locationId}/backups/${backupId}`;
  try {
    // Initiate the long-running operation to delete the backup.
    const [operation] = await client.deleteBackup({name});

    // Wait for the long-running operation to complete.
    await operation.promise();

    console.log(`Deleted backup: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete backup ${backupId} in project=${projectId}, location=${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteBackup };
// [END alloydb_v1alpha_alloydbadmin_backup_delete]