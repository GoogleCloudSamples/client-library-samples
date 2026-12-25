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

// [START container_v1beta1_clustermanager_rollback_node_pool_upgrade]
'use strict';

const {v1beta1} = require('@google-cloud/container');

const client = new v1beta1.ClusterManagerClient();

/**
 * Rolls back a previously aborted or failed GKE node pool upgrade.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone of the GKE cluster.
 * @param {string} clusterId - The name of the GKE cluster.
 * @param {string} nodePoolId - The name of the node pool to roll back.
 */
async function rollbackNodePoolUpgrade(projectId, locationId, clusterId, nodePoolId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/nodePools/${nodePoolId}`;

    const request = {
      name,
    };

    // Roll back the node pool upgrade to the previous version
    const [operation] = await client.rollbackNodePoolUpgrade(request);

    console.log(`Rollback operation started: ${operation.name}`);
    console.log(`Status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: rollbackNodePoolUpgrade failed (project=${projectId}, location=${locationId}, cluster=${clusterId}, nodePool=${nodePoolId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { rollbackNodePoolUpgrade };
// [END container_v1beta1_clustermanager_rollback_node_pool_upgrade]