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

// [START alloydb_v1beta_alloydbadmin_secondarycluster_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates a secondary AlloyDB cluster in the specified project and region.
 *
 * @param {string} clusterId - The ID of the secondary cluster to create.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the secondary cluster is created (for example, 'us-east1').
 * @param {string} primaryClusterName - The full resource name of the primary cluster to replicate from, in the format projects/{project}/locations/{region}/clusters/{cluster}.
 */
async function createSecondaryCluster(clusterId, projectId, locationId, primaryClusterName) {
  const parent = `projects/${projectId}/locations/${locationId}`;
  try {
    const cluster = {
      secondaryConfig: {
        primaryClusterName,
      },
    };

    const request = {
      parent,
      clusterId,
      cluster,
    };

    // Initiates the long-running operation to create the secondary cluster.
    const [operation] = await client.createSecondaryCluster(request);
    const [response] = await operation.promise();

    console.log(`Created secondary cluster: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Secondary cluster ${clusterId} already exists in ${parent}:`, err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Primary cluster ${primaryClusterName} or parent ${parent} not found:`, err.message);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error (${err.code}) creating secondary cluster ${clusterId} in ${parent}:`, err.message);
    }
    throw err;
  }
}

module.exports = { createSecondaryCluster };
// [END alloydb_v1beta_alloydbadmin_secondarycluster_create]