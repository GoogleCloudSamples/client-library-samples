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

// [START dataproc_v1_clustercontroller_cluster_get]
'use strict';

const {ClusterControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Gets the details of a Dataproc cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} region - The Google Cloud region where the cluster is located (for example, 'us-central1').
 * @param {string} clusterName - The name of the Dataproc cluster.
 */
async function getCluster(projectId, region, clusterName) {
  const client = new ClusterControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    const request = {
      projectId,
      region,
      clusterName,
    };

    const [cluster] = await client.getCluster(request);

    console.log(`Cluster name: ${cluster.clusterName}`);
    console.log(`Cluster status: ${cluster.status?.state}`);
    console.log(`Cluster UUID: ${cluster.clusterUuid}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found (project=${projectId}, region=${region}, cluster=${clusterName}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for cluster (project=${projectId}, region=${region}, cluster=${clusterName}): ${err.message}`);
    } else {
      console.error(`error: Failed to get cluster (project=${projectId}, region=${region}, cluster=${clusterName}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getCluster };
// [END dataproc_v1_clustercontroller_cluster_get]