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

// [START alloydb_v1alpha_alloydbadmin_backup_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Retrieves an AlloyDB backup.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region (for example, 'us-central1') where the backup is located.
 * @param {string} backupId - Identifier of the backup to retrieve.
 */
async function getBackup(projectId, locationId, backupId) {
  try {
    const name = client.backupPath(projectId, locationId, backupId);
    const request = {
      name,
    };

    const [backup] = await client.getBackup(request);

    console.log(`Backup name: ${backup.name}`);
    console.log(`Backup state: ${backup.state}`);
    console.log(`Source cluster: ${backup.clusterName}`);
    return backup;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Backup not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing backup: ${err.message}`);
    } else {
      console.error(`API error retrieving backup: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackup };
// [END alloydb_v1alpha_alloydbadmin_backup_get]