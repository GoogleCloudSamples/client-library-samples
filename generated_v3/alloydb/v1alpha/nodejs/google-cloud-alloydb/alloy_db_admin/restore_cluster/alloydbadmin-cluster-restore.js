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

// [START alloydb_v1alpha_alloydbadmin_restore_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Restores an AlloyDB cluster from an existing backup.
 *
 * @param {string} clusterId - Caller-chosen ID for the new restored cluster (for example, 'example-restored-cluster').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster will be restored and source backup resides.
 * @param {string} backupId - The ID of the source AlloyDB backup to restore from.
 */
async function restoreCluster(clusterId, projectId, locationId, backupId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const cluster = {
      networkConfig: {
        network: `projects/${projectId}/global/networks/default`,
      },
    };

    const request = {
      parent,
      clusterId,
      cluster,
      backupSource: {
        backupName: client.backupPath(projectId, locationId, backupId),
      },
    };

    const [operation] = await client.restoreCluster(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime) {
      console.log(`Creation Date: ${response.createTime.seconds}`);
    }
    console.log(`Database Version: ${response.databaseVersion}`);
    console.log(`State: ${response.state}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: backup or parent resource not found for cluster=${clusterId} backup=${backupId} project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: cluster already exists for cluster=${clusterId} project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed for cluster=${clusterId} backup=${backupId} project=${projectId} location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to restore cluster=${clusterId} from backup=${backupId} project=${projectId} location=${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { restoreCluster };
// [END alloydb_v1alpha_alloydbadmin_restore_cluster]