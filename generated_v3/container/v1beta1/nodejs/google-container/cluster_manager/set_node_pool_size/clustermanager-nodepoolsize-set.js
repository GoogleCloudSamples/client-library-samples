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

// [START container_v1beta1_clustermanager_set_node_pool_size]
'use strict';

const {v1beta1} = require('@google-cloud/container');

const client = new v1beta1.ClusterManagerClient();

/**
 * Sets the size of a node pool in a Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone in which the cluster resides.
 * @param {string} clusterId - The name of the cluster.
 * @param {string} nodePoolId - The name of the node pool.
 * @param {string|number} nodeCount - The desired node count for the pool.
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

    // Wait for the long-running operation to complete.
    let currentOperation = operation;
    const operationName = operation.name.startsWith('projects/')
      ? operation.name
      : `projects/${projectId}/locations/${locationId}/operations/${operation.name}`;

    while (
      currentOperation.status !== 'DONE' &&
      currentOperation.status !== 3 &&
      currentOperation.status !== 'ABORTING' &&
      currentOperation.status !== 4
    ) {
      await new Promise(resolve => setTimeout(resolve, 5000));
      const [fetchedOperation] = await client.getOperation({
        name: operationName,
      });
      currentOperation = fetchedOperation;
    }

    if ((currentOperation.status === 'DONE' || currentOperation.status === 3) && !currentOperation.error) {
      console.log(`Operation ID: ${currentOperation.name}`);
      console.log(`Location: ${currentOperation.location || locationId}`);
      console.log(`Node Count: ${nodeCount}`);
      console.log(`Status: ${currentOperation.status}`);
    } else {
      const errorDetail = currentOperation.error
        ? currentOperation.error.message
        : currentOperation.statusMessage || '';
      throw new Error(
        `Operation finished with status ${currentOperation.status}: ${errorDetail}`
      );
    }
  } catch (err) {
    console.error(
      `error: setNodePoolSize failed for project=${projectId} location=${locationId} cluster=${clusterId} nodePool=${nodePoolId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { setNodePoolSize };
// [END container_v1beta1_clustermanager_set_node_pool_size]