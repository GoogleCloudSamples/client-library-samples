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

// [START dataproc_v1_clustercontroller_stop_cluster]
'use strict';

const {ClusterControllerClient} = require('@google-cloud/dataproc');

/**
 * Stops a running Dataproc cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} region - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterName - The name of the Dataproc cluster to stop.
 */
async function stopCluster(projectId, region, clusterName) {
  const client = new ClusterControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    const request = {
      projectId,
      region,
      clusterName,
    };

    const [operation] = await client.stopCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster Name: ${response.clusterName}`);
    console.log(`Cluster UUID: ${response.clusterUuid}`);
    console.log(`Status: ${response.status ? response.status.state : 'UNKNOWN'}`);
  } catch (err) {
    console.error(
      `error: failed to stop cluster ${clusterName} in project ${projectId}, region ${region}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { stopCluster };
// [END dataproc_v1_clustercontroller_stop_cluster]