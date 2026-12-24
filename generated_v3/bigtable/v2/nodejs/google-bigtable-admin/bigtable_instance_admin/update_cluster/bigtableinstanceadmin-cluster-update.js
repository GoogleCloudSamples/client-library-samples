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

// [START bigtable_v2_bigtableinstanceadmin_cluster_update]
'use strict';

const {v2} = require('@google-cloud/bigtable');

const client = new v2.BigtableInstanceAdminClient();

/**
 * Updates the serve node count of an existing Bigtable cluster.
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the Bigtable cluster.
 * @param {string} instanceId - The ID of the Bigtable instance containing the cluster.
 * @param {string} clusterId - The ID of the Bigtable cluster to update.
 */
async function updateCluster(projectId, instanceId, clusterId) {
  try {
    const clusterPath = `projects/${projectId}/instances/${instanceId}/clusters/${clusterId}`;

    // Retrieve the existing cluster configuration
    const [cluster] = await client.getCluster({name: clusterPath});

    // Clear output-only state field and update the node count to resize the cluster
    delete cluster.state;
    cluster.serveNodes = 3;

    // Send the full cluster replacement and wait for the operation to complete
    const [operation] = await client.updateCluster(cluster);
    const [response] = await operation.promise();

    console.log(`Updated cluster: ${response.name}`);
    console.log(`Cluster node count: ${response.serveNodes}`);
  } catch (err) {
    console.error(
      `error: failed to update cluster ${clusterId} in instance ${instanceId} for project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateCluster };
// [END bigtable_v2_bigtableinstanceadmin_cluster_update]