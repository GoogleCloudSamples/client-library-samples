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

// [START container_v1beta1_clustermanager_cluster_delete]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Deletes a Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone where the cluster is located (for example, 'us-central1' or 'us-central1-a').
 * @param {string} clusterId - The identifier of the cluster to delete.
 */
async function deleteCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
    };

    const [operation] = await client.deleteCluster(request);
    console.log(`Cluster deletion initiated: ${name}`);
    console.log(`Operation ID: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Cluster not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Deletion precondition failed: ${err.message}`);
    } else {
      console.error(`Cluster deletion failed with error code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCluster };
// [END container_v1beta1_clustermanager_cluster_delete]