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

// [START alloydb_v1_alloydbadmin_cluster_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Updates an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the AlloyDB cluster to update. The ID must consist of lowercase letters, digits, and hyphens.
 */
async function updateCluster(projectId, locationId, clusterId) {
  try {
    const cluster = {
      name: client.clusterPath(projectId, locationId, clusterId),
      displayName: 'Updated Cluster Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      cluster,
      updateMask,
    };

    const [operation] = await client.updateCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster updated: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Cluster state does not allow updates (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update cluster (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateCluster };
// [END alloydb_v1_alloydbadmin_cluster_update]