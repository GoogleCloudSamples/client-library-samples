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

// [START container_v1_clustermanager_set_node_pool_size]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Resizes a node pool in a Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone) where the cluster resides.
 * @param {string} clusterId - The caller-chosen name of the cluster.
 * @param {string} nodePoolId - The caller-chosen name of the node pool to resize.
 * @param {number|string} nodeCount - The desired node count for the node pool.
 */
async function setNodePoolSize(projectId, locationId, clusterId, nodePoolId, nodeCount) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/nodePools/${nodePoolId}`;
    const request = {
      name,
      nodeCount: Number(nodeCount),
    };

    const [operation] = await client.setNodePoolSize(request);
    console.log(`SetNodePoolSize operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster or node pool not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}, nodeCount=${nodeCount}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}): ${err.message}`);
    } else {
      console.error(`error: Failed to set node pool size (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}, nodeCount=${nodeCount}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setNodePoolSize };
// [END container_v1_clustermanager_set_node_pool_size]