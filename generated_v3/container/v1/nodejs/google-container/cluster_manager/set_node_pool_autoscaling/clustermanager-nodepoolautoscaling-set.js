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

// [START container_v1_clustermanager_set_node_pool_autoscaling]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Configures autoscaling settings for a GKE node pool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone of the cluster.
 * @param {string} clusterId - The name of the GKE cluster.
 * @param {string} nodePoolId - The name of the node pool to configure autoscaling for.
 */
async function setNodePoolAutoscaling(projectId, locationId, clusterId, nodePoolId) {
  try {
    const autoscaling = {
      enabled: true,
      minNodeCount: 1,
      maxNodeCount: 5,
    };

    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/nodePools/${nodePoolId}`;

    const request = {
      name,
      autoscaling,
    };

    const [operation] = await client.setNodePoolAutoscaling(request);
    console.log(`Node pool autoscaling update operation initiated: ${operation.name}`);
    console.log(`Status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster or node pool not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, nodePool=${nodePoolId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed for node pool update (project=${projectId}, location=${locationId}, cluster=${clusterId}, nodePool=${nodePoolId}): ${err.message}`);
    } else {
      console.error(`error: failed to configure node pool autoscaling (project=${projectId}, location=${locationId}, cluster=${clusterId}, nodePool=${nodePoolId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setNodePoolAutoscaling };
// [END container_v1_clustermanager_set_node_pool_autoscaling]