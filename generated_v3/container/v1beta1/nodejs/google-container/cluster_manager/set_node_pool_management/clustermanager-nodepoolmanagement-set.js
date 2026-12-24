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

// [START container_v1beta1_clustermanager_set_node_pool_management]
'use strict';

const {v1beta1} = require('@google-cloud/container');

const client = new v1beta1.ClusterManagerClient();

/**
 * Updates the management configuration for a specified node pool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone) in which the cluster resides (for example, us-central1-a or us-central1).
 * @param {string} clusterId - The caller-chosen identifier of the GKE cluster.
 * @param {string} nodePoolId - The caller-chosen identifier of the node pool.
 */
async function setNodePoolManagement(projectId, locationId, clusterId, nodePoolId) {
  try {
    const management = {
      autoRepair: true,
      autoUpgrade: true,
    };
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/nodePools/${nodePoolId}`;

    const request = {
      name,
      management,
    };

    const [operation] = await client.setNodePoolManagement(request);
    console.log(`Node pool management update initiated. Operation name: ${operation.name}`);
  } catch (err) {
    console.error(
      `error: Failed to set node pool management (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { setNodePoolManagement };
// [END container_v1beta1_clustermanager_set_node_pool_management]