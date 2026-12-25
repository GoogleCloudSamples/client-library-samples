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

'use strict';

// [START bigtable_v2_bigtabletableadmin_backup_create]

const {BigtableTableAdminClient} = require('@google-cloud/bigtable').v2;
const {status} = require('@grpc/grpc-js');

const client = new BigtableTableAdminClient();

/**
 * Creates a backup of a Cloud Bigtable table.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The ID of the Bigtable instance containing the cluster and table (for example, 'example-instance-id').
 * @param {string} clusterId - The ID of the cluster in which the backup is stored (for example, 'example-cluster-id').
 * @param {string} backupId - A caller-chosen unique identifier for the new backup to create. Must be between 1 and 50 characters in length and match the regex `[_a-zA-Z0-9][-_.a-zA-Z0-9]*` (for example, 'example-backup-id').
 * @param {string} tableId - The ID of the source Cloud Bigtable table to back up (for example, 'example-table-id').
 */
async function createBackup(projectId, instanceId, clusterId, backupId, tableId) {
  try {
    const parent = `projects/${projectId}/instances/${instanceId}/clusters/${clusterId}`;
    const backup = {
      sourceTable: `projects/${projectId}/instances/${instanceId}/tables/${tableId}`,
      expireTime: {
        seconds: Math.floor(Date.now() / 1000) + 7 * 3600,
        nanos: 0,
      },
    };

    const [operation] = await client.createBackup({
      parent,
      backupId,
      backup,
    });

    const [response] = await operation.promise();
    console.log(`Backup created successfully: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the backup identifier is unique: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateBackup failed for backup ${backupId} on table ${tableId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigtable_v2_bigtabletableadmin_backup_create]

module.exports = {createBackup};