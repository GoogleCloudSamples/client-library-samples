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

// [START alloydb_v1beta_alloydbadmin_cluster_delete]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Deletes an AlloyDB cluster and waits for the operation to complete.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster to delete.
 */
async function deleteCluster(projectId, locationId, clusterId) {
  try {
    const name = client.clusterPath(projectId, locationId, clusterId);

    const request = {
      name,
    };

    // Initiates the cluster deletion and awaits the long-running operation
    const [operation] = await client.deleteCluster(request);
    await operation.promise();

    console.log(`Cluster deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Cluster not found for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Precondition failed for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to delete cluster for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteCluster };
// [END alloydb_v1beta_alloydbadmin_cluster_delete]