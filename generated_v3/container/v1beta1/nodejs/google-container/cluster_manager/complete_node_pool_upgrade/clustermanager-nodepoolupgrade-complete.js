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

// [START container_v1beta1_clustermanager_complete_node_pool_upgrade]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container').v1beta1;

const client = new ClusterManagerClient();

/**
 * Completes an ongoing node pool upgrade.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone for the cluster.
 * @param {string} clusterId - The name or ID of the cluster.
 * @param {string} nodePoolId - The name or ID of the node pool.
 */
async function completeNodePoolUpgrade(projectId, locationId, clusterId, nodePoolId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/nodePools/${nodePoolId}`;
    const request = {
      name,
    };

    await client.completeNodePoolUpgrade(request);
    console.log(`Successfully completed upgrade for node pool: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to complete node pool upgrade (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, nodePoolId=${nodePoolId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { completeNodePoolUpgrade };
// [END container_v1beta1_clustermanager_complete_node_pool_upgrade]