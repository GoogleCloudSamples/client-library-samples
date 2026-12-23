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

// [START gkemulticloud_v1_attachedclusters_attachedcluster_get]
'use strict';

const {AttachedClustersClient} = require('@google-cloud/gkemulticloud');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves an existing Anthos attached cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the attached cluster is located (for example, 'us-west1').
 * @param {string} attachedClusterId - The client-assigned ID of the Attached Cluster (for example, 'example-attached-cluster').
 */
async function getAttachedCluster(projectId, locationId, attachedClusterId) {
  const client = new AttachedClustersClient({
    apiEndpoint: `${locationId}-gkemulticloud.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/attachedClusters/${attachedClusterId}`;
    const request = {
      name,
    };

    const [cluster] = await client.getAttachedCluster(request);

    console.log(`Cluster Name: ${cluster.name}`);
    console.log(`Cluster State: ${cluster.state}`);
    if (cluster.createTime && cluster.createTime.seconds) {
      const createDate = new Date(Number(cluster.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    console.log(`Platform Version: ${cluster.platformVersion}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: attached cluster not found (project=${projectId}, location=${locationId}, attachedClusterId=${attachedClusterId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied retrieving attached cluster (project=${projectId}, location=${locationId}, attachedClusterId=${attachedClusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to retrieve attached cluster (project=${projectId}, location=${locationId}, attachedClusterId=${attachedClusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getAttachedCluster };
// [END gkemulticloud_v1_attachedclusters_attachedcluster_get]