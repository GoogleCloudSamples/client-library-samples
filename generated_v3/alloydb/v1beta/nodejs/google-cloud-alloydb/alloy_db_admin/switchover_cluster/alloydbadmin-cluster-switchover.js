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

// [START alloydb_v1beta_alloydbadmin_switchover_cluster]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Switches over an AlloyDB secondary cluster to primary.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the secondary cluster is located.
 * @param {string} clusterId - The caller-chosen ID of the secondary cluster to switch over to primary.
 */
async function switchoverCluster(projectId, locationId, clusterId) {
  try {
    const name = client.clusterPath(projectId, locationId, clusterId);

    const request = {
      name,
    };

    // Initiate the long-running switchover operation
    const [operation] = await client.switchoverCluster(request);

    // Wait for the switchover operation to complete
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    console.log(`Cluster Type: ${response.clusterType}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster ${clusterId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed switching over cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to switch over cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { switchoverCluster };
// [END alloydb_v1beta_alloydbadmin_switchover_cluster]