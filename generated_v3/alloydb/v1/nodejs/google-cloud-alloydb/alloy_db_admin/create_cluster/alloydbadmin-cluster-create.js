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

// [START alloydb_v1_alloydbadmin_cluster_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates an AlloyDB cluster.
 *
 * @param {string} clusterId - The ID of the cluster to create (for example, 'example-cluster').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} networkId - The VPC network ID (for example, 'default').
 */
async function createCluster(clusterId, projectId, locationId, networkId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const cluster = {
      networkConfig: {
        network: `projects/${projectId}/global/networks/${networkId}`,
      },
      initialUser: {
        user: 'postgres',
        password: 'example-secure-password',
      },
    };

    const [operation] = await client.createCluster({
      parent,
      clusterId,
      cluster,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Cluster created: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Cluster already exists: ${err.message}`);
    } else if (err.code) {
      console.error(`Google API error (${err.code}): ${err.message}`);
    } else {
      console.error('Failed to create cluster:', err.message);
    }
    throw err;
  }
}

module.exports = { createCluster };
// [END alloydb_v1_alloydbadmin_cluster_create]