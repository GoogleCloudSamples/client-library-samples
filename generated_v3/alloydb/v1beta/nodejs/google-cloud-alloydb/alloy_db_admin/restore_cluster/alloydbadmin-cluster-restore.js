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

// [START alloydb_v1beta_alloydbadmin_restore_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Restores an AlloyDB cluster from an existing backup.
 *
 * @param {string} clusterId - The ID of the restored cluster (for example, 'example-cluster').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster and backup are located (for example, 'us-central1').
 * @param {string} backupId - The ID of the source backup to restore from (for example, 'example-backup').
 * @param {string} networkId - The ID of the Compute Engine VPC network to attach to the cluster (for example, 'default').
 */
async function restoreCluster(clusterId, projectId, locationId, backupId, networkId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const cluster = {
      networkConfig: {
        network: `projects/${projectId}/global/networks/${networkId}`,
      },
    };

    const request = {
      parent,
      clusterId,
      cluster,
      backupSource: {
        backupName: `projects/${projectId}/locations/${locationId}/backups/${backupId}`,
      },
    };

    // RestoreCluster is a long-running operation; wait for it to complete.
    const [operation] = await client.restoreCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster restored: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(`Create Time: ${response.createTime.seconds}`);
    }
    if (response.databaseVersion) {
      console.log(`Database Version: ${response.databaseVersion}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to restore cluster (project=${projectId}, location=${locationId}, cluster=${clusterId}, backup=${backupId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { restoreCluster };
// [END alloydb_v1beta_alloydbadmin_restore_cluster]