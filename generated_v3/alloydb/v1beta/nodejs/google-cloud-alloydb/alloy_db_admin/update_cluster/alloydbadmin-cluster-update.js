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

// [START alloydb_v1beta_alloydbadmin_cluster_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Updates the display name of an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the existing AlloyDB cluster to update.
 */
async function updateCluster(projectId, locationId, clusterId) {
  try {
    const cluster = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`,
      displayName: 'Updated Cluster Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      cluster,
      updateMask,
    };

    // UpdateCluster is a long-running operation; await initial call then wait for completion
    const [operation] = await client.updateCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster updated successfully: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: failed precondition updating cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: AlloyDB RPC error (${err.code}) updating cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateCluster };
// [END alloydb_v1beta_alloydbadmin_cluster_update]