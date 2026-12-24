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

// [START dataproc_v1_clustercontroller_diagnose_cluster]
'use strict';

const {ClusterControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Collects diagnostic information for a Dataproc cluster.
 *
 * @param {string} projectId - The Google Cloud project ID that the cluster belongs to.
 * @param {string} region - The Dataproc region in which the cluster is located (for example, 'us-central1').
 * @param {string} clusterName - The name of the Dataproc cluster to diagnose. Caller-chosen identifier specified at cluster creation time.
 */
async function diagnoseCluster(projectId, region, clusterName) {
  const client = new ClusterControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    const request = {
      projectId,
      region,
      clusterName,
    };

    // Initiate the long-running operation to collect cluster diagnostic information.
    const [operation] = await client.diagnoseCluster(request);

    // Wait for the long-running diagnostic operation to finish.
    const [response] = await operation.promise();

    console.log(`Cluster diagnosis output URI: ${response.outputUri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: cluster ${clusterName} not found in project ${projectId}, region ${region}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: cluster ${clusterName} state invalid for diagnosis in project ${projectId}, region ${region}: ${err.message}`
      );
    } else {
      console.error(
        `error: diagnosing cluster ${clusterName} in project ${projectId}, region ${region}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { diagnoseCluster };
// [END dataproc_v1_clustercontroller_diagnose_cluster]