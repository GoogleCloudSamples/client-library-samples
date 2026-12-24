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

// [START container_v1beta1_clustermanager_set_network_policy]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container').v1beta1;

const client = new ClusterManagerClient();

/**
 * Sets the network policy configuration for a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone where the cluster resides (for example, 'us-central1' or 'us-central1-a').
 * @param {string} clusterId - The ID of the GKE cluster to configure network policy for.
 */
async function setNetworkPolicy(projectId, locationId, clusterId) {
  try {
    const networkPolicy = {
      enabled: true,
      provider: 'CALICO',
    };

    const clusterName = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name: clusterName,
      networkPolicy,
    };

    const [operation] = await client.setNetworkPolicy(request);
    console.log(`Network policy configuration initiated for cluster: ${clusterId}`);
    console.log(`Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(`error: setNetworkPolicy failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    throw err;
  }
}

module.exports = { setNetworkPolicy };
// [END container_v1beta1_clustermanager_set_network_policy]