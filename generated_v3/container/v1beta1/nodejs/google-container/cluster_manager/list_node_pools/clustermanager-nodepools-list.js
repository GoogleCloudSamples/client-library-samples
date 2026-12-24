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

// [START container_v1beta1_clustermanager_nodepools_list]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Lists node pools for a given Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone of the GKE cluster (for example, 'us-central1' or 'us-central1-c').
 * @param {string} clusterId - The name of the cluster whose node pools are to be listed.
 */
async function listNodePools(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      parent,
    };

    const [response] = await client.listNodePools(request);

    if (response.nodePools && response.nodePools.length > 0) {
      for (const nodePool of response.nodePools) {
        console.log(`Node pool name: ${nodePool.name}`);
        console.log(`Node pool status: ${nodePool.status}`);
        console.log(`Node pool version: ${nodePool.version}`);
      }
    } else {
      console.log('No node pools found for the cluster.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: target cluster or location not found (project_id=${projectId}, location_id=${locationId}, cluster_id=${clusterId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing cluster node pools (project_id=${projectId}, location_id=${locationId}, cluster_id=${clusterId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument provided (project_id=${projectId}, location_id=${locationId}, cluster_id=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: failed to list node pools (project_id=${projectId}, location_id=${locationId}, cluster_id=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listNodePools };
// [END container_v1beta1_clustermanager_nodepools_list]