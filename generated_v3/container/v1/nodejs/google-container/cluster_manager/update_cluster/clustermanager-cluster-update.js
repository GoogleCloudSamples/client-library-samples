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

// [START container_v1_clustermanager_cluster_update]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Updates a Google Kubernetes Engine (GKE) cluster configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone for the cluster (for example, 'us-central1' or 'us-central1-a').
 * @param {string} clusterId - The identifier of the cluster to update.
 */
async function updateCluster(projectId, locationId, clusterId) {
  try {
    const clusterName = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    // Retrieve the current cluster state to acquire its etag for concurrency control.
    const [cluster] = await client.getCluster({
      name: clusterName,
    });

    const update = {
      etag: cluster.etag,
      desiredVerticalPodAutoscaling: {
        enabled: true,
      },
    };

    let [operation] = await client.updateCluster({
      name: clusterName,
      update,
    });

    console.log(`Update operation started: ${operation.name}`);

    // Wait for the long-running operation to complete.
    const operationName = operation.name.startsWith('projects/')
      ? operation.name
      : `projects/${projectId}/locations/${locationId}/operations/${operation.name}`;

    // Status can be returned as a string ('DONE') or protobuf enum number (3 for DONE, 4 for ABORTING).
    while (
      operation.status !== 'DONE' &&
      operation.status !== 3 &&
      operation.status !== 'ABORTING' &&
      operation.status !== 4
    ) {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [operation] = await client.getOperation({
        name: operationName,
      });
    }

    if (operation.error) {
      throw new Error(
        `Cluster update operation failed: ${operation.error.message || JSON.stringify(operation.error)}`
      );
    }

    console.log(`Cluster update finished with status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: cluster or operation not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: precondition failed during cluster update (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.ABORTED) {
      console.error(
        `error: concurrent update conflict (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to update cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateCluster };
// [END container_v1_clustermanager_cluster_update]