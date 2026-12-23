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

// [START alloydb_v1_alloydbadmin_promote_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Promotes a secondary AlloyDB cluster to a standalone primary cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster is located.
 * @param {string} clusterId - The ID of the secondary AlloyDB cluster to promote.
 */
async function promoteCluster(projectId, locationId, clusterId) {
  try {
    const name = client.clusterPath(projectId, locationId, clusterId);

    const [operation] = await client.promoteCluster({name});
    const [response] = await operation.promise();

    console.log(`Cluster promoted: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: cluster cannot be promoted (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to promote cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {promoteCluster};
// [END alloydb_v1_alloydbadmin_promote_cluster]