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

// [START bigtable_v2_bigtabletableadmin_backup_get]
'use strict';

const {v2: {BigtableTableAdminClient}} = require('@google-cloud/bigtable');
const {status} = require('@grpc/grpc-js');

const client = new BigtableTableAdminClient();

/**
 * Use the getBackup method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} clusterId - ID of the Cluster (for example, 'example-cluster-id')
 * @param {string} backupId - ID of the Cloud Bigtable backup to retrieve (for example, 'example-backup-id'). Must be 1 to 50 characters in length and match `[_a-zA-Z0-9][-_.a-zA-Z0-9]*`.
 */
async function getBackup(projectId, instanceId, clusterId, backupId) {
  try {
    const name = `projects/${projectId}/instances/${instanceId}/clusters/${clusterId}/backups/${backupId}`;

    const [backup] = await client.getBackup({name});

    console.log(`Backup: ${backup.name}`);
    console.log(`Source table: ${backup.sourceTable}`);
    console.log(`State: ${backup.state}`);
    console.log(`Size (bytes): ${backup.sizeBytes}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: backup not found (projectId=${projectId}, instanceId=${instanceId}, clusterId=${clusterId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied retrieving backup (projectId=${projectId}, instanceId=${instanceId}, clusterId=${clusterId}, backupId=${backupId}): ${err.message}`);
    } else {
      console.error(`error: API error retrieving backup (projectId=${projectId}, instanceId=${instanceId}, clusterId=${clusterId}, backupId=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackup };
// [END bigtable_v2_bigtabletableadmin_backup_get]