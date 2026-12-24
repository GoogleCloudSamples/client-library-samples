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

// [START redis_v1_cloudrediscluster_cluster_delete]
'use strict';

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClusterClient();

/**
 * Deletes a Redis cluster in the specified project and region.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterId - The caller-chosen ID of the Redis cluster to delete (for example, 'example-cluster'). Must start with a letter, end with a letter or number, and contain 1-63 lowercase letters, numbers, or hyphens.
 */
async function deleteCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const [operation] = await client.deleteCluster({name});
    console.log(`Waiting for operation ${operation.name} to complete...`);
    await operation.promise();
    console.log(`Cluster deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster ${clusterId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed deleting cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.CANCELLED) {
      console.error(`error: delete operation cancelled for cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to delete cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCluster };
// [END redis_v1_cloudrediscluster_cluster_delete]