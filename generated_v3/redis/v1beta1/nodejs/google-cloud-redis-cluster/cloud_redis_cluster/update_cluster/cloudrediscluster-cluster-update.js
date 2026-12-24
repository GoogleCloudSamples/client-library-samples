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

// [START redis_v1beta1_cloudrediscluster_cluster_update]
'use strict';

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClusterClient();

/**
 * Updates the replica count of an existing Redis cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Redis cluster resides.
 * @param {string} clusterId - The ID of the Redis cluster.
 */
async function updateCluster(projectId, locationId, clusterId) {
  try {
    const cluster = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`,
      replicaCount: 1,
    };
    const updateMask = {
      paths: ['replica_count'],
    };

    const [operation] = await client.updateCluster({
      cluster,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Cluster updated successfully: ${response.name}`);
    console.log(`Cluster replica count: ${response.replicaCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed for cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to update cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateCluster };
// [END redis_v1beta1_cloudrediscluster_cluster_update]