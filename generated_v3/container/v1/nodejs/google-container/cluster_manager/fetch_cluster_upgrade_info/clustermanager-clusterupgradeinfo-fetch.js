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

// [START container_v1_clustermanager_fetch_cluster_upgrade_info]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Use the fetchClusterUpgradeInfo method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterId - ID of the Cluster (for example, 'example-cluster-id')
 */
async function fetchClusterUpgradeInfo(projectId, locationId, clusterId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
  try {
    const [response] = await client.fetchClusterUpgradeInfo({name});

    console.log(`Cluster upgrade info retrieved for: ${name}`);
    console.log(JSON.stringify(response, null, 2));
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied accessing cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to fetch cluster upgrade info (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { fetchClusterUpgradeInfo };
// [END container_v1_clustermanager_fetch_cluster_upgrade_info]