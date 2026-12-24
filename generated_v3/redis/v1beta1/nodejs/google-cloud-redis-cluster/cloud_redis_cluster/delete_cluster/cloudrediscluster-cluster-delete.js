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

// [START redis_v1beta1_cloudrediscluster_cluster_delete]
'use strict';

const {v1beta1} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.CloudRedisClusterClient();

/**
 * Deletes a Redis cluster.
 *
 * @param {string} projectId - The Google Cloud project ID of the Redis cluster.
 * @param {string} locationId - The Google Cloud region where the Redis cluster resides (for example, 'us-central1').
 * @param {string} clusterId - The caller-specified identifier of the Redis cluster to delete (for example, 'example-cluster'). Must be 1-63 characters, start with a letter, end with a letter or digit, and contain only lowercase letters, digits, and hyphens.
 */
async function deleteCluster(projectId, locationId, clusterId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

  try {
    const request = {
      name,
    };

    // Initiates the long-running operation to delete the cluster.
    const [operation] = await client.deleteCluster(request);

    // Waits for the deletion operation to complete.
    await operation.promise();

    console.log(`Deleted cluster: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found: ${name} (project=${projectId}, location=${locationId}, cluster=${clusterId})`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed for cluster ${name} (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete cluster ${name} (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCluster };
// [END redis_v1beta1_cloudrediscluster_cluster_delete]