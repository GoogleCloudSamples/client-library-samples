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

// [START dataproc_v1_clustercontroller_clusters_list]
'use strict';

const {ClusterControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Lists Dataproc clusters in a project and region.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} region - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listClusters(projectId, region) {
  const regionalClient = new ClusterControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });
  try {
    const request = {
      projectId,
      region,
    };

    const [clusters] = await regionalClient.listClusters(request);

    console.log(`Clusters in project ${projectId}, region ${region}:`);
    for (const cluster of clusters) {
      const state = cluster.status ? cluster.status.state : 'UNKNOWN';
      console.log(`- Cluster name: ${cluster.clusterName}, status: ${state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: project or region not found (projectId=${projectId}, region=${region}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for Dataproc clusters (projectId=${projectId}, region=${region}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument provided (projectId=${projectId}, region=${region}): ${err.message}`);
    } else {
      console.error(`error: failed to list clusters (projectId=${projectId}, region=${region}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listClusters };
// [END dataproc_v1_clustercontroller_clusters_list]