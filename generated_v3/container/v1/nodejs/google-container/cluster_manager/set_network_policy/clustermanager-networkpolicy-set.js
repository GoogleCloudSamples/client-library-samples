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

// [START container_v1_clustermanager_set_network_policy]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

/**
 * Configures the network policy for a specified Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Compute Engine zone or region where the cluster resides.
 * @param {string} clusterId - The caller-chosen name of the cluster.
 */
async function setNetworkPolicy(projectId, locationId, clusterId) {
  const client = new ClusterManagerClient();
  try {
    const clusterName = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    // The network policy addon must be enabled on the cluster before policy enforcement can be set on nodes.
    const [cluster] = await client.getCluster({name: clusterName});
    const isAddonDisabled =
      !cluster.addonsConfig?.networkPolicyConfig ||
      cluster.addonsConfig.networkPolicyConfig.disabled;

    if (isAddonDisabled) {
      const [addonOperation] = await client.setAddonsConfig({
        name: clusterName,
        addonsConfig: {
          networkPolicyConfig: {
            disabled: false,
          },
        },
      });

      const opName = addonOperation.name.startsWith('projects/')
        ? addonOperation.name
        : `projects/${projectId}/locations/${locationId}/operations/${addonOperation.name}`;

      let [currentOp] = await client.getOperation({name: opName});
      while (currentOp.status !== 'DONE' && currentOp.status !== 3) {
        if (currentOp.error) {
          throw new Error(currentOp.error.message || JSON.stringify(currentOp.error));
        }
        await new Promise(resolve => setTimeout(resolve, 5000));
        [currentOp] = await client.getOperation({name: opName});
      }
    }

    const networkPolicy = {
      provider: 'CALICO',
      enabled: true,
    };

    const request = {
      name: clusterName,
      networkPolicy,
    };

    const [operation] = await client.setNetworkPolicy(request);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Operation Type: ${operation.operationType}`);
    console.log(`Status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: failed to set network policy (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = { setNetworkPolicy };
// [END container_v1_clustermanager_set_network_policy]