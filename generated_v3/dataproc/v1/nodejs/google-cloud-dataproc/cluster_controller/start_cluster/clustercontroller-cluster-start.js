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

// [START dataproc_v1_clustercontroller_start_cluster]
'use strict';

const {ClusterControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Start a stopped Dataproc cluster in the specified region.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} region - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterName - The name of the Dataproc cluster to start. Must start with a lowercase letter, and can contain up to 51 lowercase letters, numbers, and hyphens.
 */
async function startCluster(projectId, region, clusterName) {
  const clientOptions =
    region === 'global' ? {} : {apiEndpoint: `${region}-dataproc.googleapis.com`};
  const client = new ClusterControllerClient(clientOptions);

  try {
    const request = {
      projectId,
      region,
      clusterName,
    };

    // StartCluster initiates a long-running operation to start a stopped cluster.
    const [operation] = await client.startCluster(request);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Cluster ID: ${response.clusterUuid}`);
    console.log(`Cluster Name: ${response.clusterName}`);
    if (response.status && response.status.state) {
      console.log(`State: ${response.status.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: cluster ${clusterName} not found in project ${projectId} region ${region}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: cluster ${clusterName} in project ${projectId} region ${region} is in an invalid state: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied for cluster ${clusterName} in project ${projectId} region ${region}: ${err.message}`
      );
    } else {
      console.error(
        `error: failed to start cluster ${clusterName} in project ${projectId} region ${region}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { startCluster };
// [END dataproc_v1_clustercontroller_start_cluster]