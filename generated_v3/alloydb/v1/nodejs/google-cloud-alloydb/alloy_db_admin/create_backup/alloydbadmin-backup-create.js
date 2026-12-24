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

// [START alloydb_v1_alloydbadmin_backup_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Creates an on-demand AlloyDB backup for a cluster.
 *
 * @param {string} backupId - The caller-chosen ID for the new backup. Must begin with a letter, contain only lowercase letters, digits, and hyphens, and be 1 to 63 characters long.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} clusterId - The ID of the source AlloyDB cluster to back up.
 */
async function createBackup(backupId, projectId, locationId, clusterId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const backup = {
      clusterName: client.clusterPath(projectId, locationId, clusterId),
      type: 'ON_DEMAND',
    };

    const request = {
      parent,
      backupId,
      backup,
    };

    // Initiates the long-running operation to create the backup
    const [operation] = await client.createBackup(request);

    // Waits for the operation to complete
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime) {
      console.log(`Creation Date: ${response.createTime.seconds}`);
    }
    console.log(`Cluster Name: ${response.clusterName}`);
    console.log(`State: ${response.state}`);
    console.log(`Type: ${response.type}`);
  } catch (err) {
    console.error(
      `error: createBackup failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, backupId=${backupId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createBackup };
// [END alloydb_v1_alloydbadmin_backup_create]