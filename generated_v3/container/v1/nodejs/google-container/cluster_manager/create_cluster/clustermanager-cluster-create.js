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

// [START container_v1_clustermanager_cluster_create]

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Use the createCluster method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone where the cluster will be created, such as 'us-central1' or 'us-central1-a'.
 * @param {string} clusterId - The caller-chosen unique identifier for the cluster. Must be 1 to 40 characters, start with a letter, end with an alphanumeric character, and contain only lowercase letters, digits, and hyphens.
 */
async function createCluster(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const defaultNodePool = {
      name: 'default-pool',
      initialNodeCount: 1,
    };
    const cluster = {
      name: clusterId,
      description: 'Sample GKE cluster',
      nodePools: [defaultNodePool],
    };

    const request = {
      parent,
      cluster,
    };

    const [operation] = await client.createCluster(request);
    console.log(`Cluster creation initiated. Operation name: ${operation.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the cluster identifier is unique within the targeted location: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the cluster configuration meets parameter requirements: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateCluster request failed for cluster ${clusterId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END container_v1_clustermanager_cluster_create]

module.exports = { createCluster };