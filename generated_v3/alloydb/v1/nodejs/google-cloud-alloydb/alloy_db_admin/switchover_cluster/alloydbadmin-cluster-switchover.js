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

// [START alloydb_v1_alloydbadmin_switchover_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Use the switchoverCluster method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the secondary cluster is located.
 * @param {string} clusterId - The ID of the existing secondary cluster to be promoted to primary.
 */
async function switchoverCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      name,
    };

    // Initiate the switchover long-running operation
    const [operation] = await client.switchoverCluster(request);

    // Wait for the switchover operation to complete
    const [cluster] = await operation.promise();

    console.log(`Switched over cluster successfully: ${cluster.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Target cluster not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed for cluster switchover: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Switchover failed with unexpected status: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { switchoverCluster };
// [END alloydb_v1_alloydbadmin_switchover_cluster]