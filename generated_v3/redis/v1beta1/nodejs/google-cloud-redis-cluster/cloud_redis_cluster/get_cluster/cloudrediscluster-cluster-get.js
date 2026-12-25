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

// [START redis_v1beta1_cloudrediscluster_cluster_get]

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClusterClient();

/**
 * Use the getCluster method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Redis cluster is located.
 * @param {string} clusterId - The ID of the Redis cluster to retrieve. This is caller-chosen when creating the cluster.
 */
async function getCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const [cluster] = await client.getCluster({name});

    console.log(`Retrieved cluster: ${cluster.name}`);
    console.log(`Cluster state: ${cluster.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetCluster request failed for cluster ${clusterId} in location ${locationId} for project ${projectId}: ${err.message}`
    );
  }
}

// [END redis_v1beta1_cloudrediscluster_cluster_get]

module.exports = { getCluster };