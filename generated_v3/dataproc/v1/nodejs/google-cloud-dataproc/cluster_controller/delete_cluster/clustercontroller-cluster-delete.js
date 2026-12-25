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

// [START dataproc_v1_clustercontroller_cluster_delete]
'use strict';

const {ClusterControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Dataproc cluster in a specified project and region.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} region - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterName - The name of the Dataproc cluster to delete. This is a caller-chosen identifier specified when the cluster was created.
 */
async function deleteCluster(projectId, region, clusterName) {
  const client = new ClusterControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    const request = {
      projectId,
      region,
      clusterName,
    };

    // Initiate the cluster deletion request
    const [operation] = await client.deleteCluster(request);
    console.log(`Waiting for deletion of cluster ${clusterName} to complete.`);

    // Wait for the long-running operation to complete
    await operation.promise();
    console.log(`Cluster ${clusterName} deleted successfully.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster ${clusterName} not found in project ${projectId}, region ${region}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: cluster ${clusterName} cannot be deleted in its current state in project ${projectId}, region ${region}: ${err.message}`);
    } else {
      console.error(`error: deleting cluster ${clusterName} in project ${projectId}, region ${region}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { deleteCluster };
// [END dataproc_v1_clustercontroller_cluster_delete]