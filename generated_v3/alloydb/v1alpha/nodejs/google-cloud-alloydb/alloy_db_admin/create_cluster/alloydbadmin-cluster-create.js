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

// [START alloydb_v1alpha_alloydbadmin_cluster_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates an AlloyDB cluster within a specified project and location.
 *
 * @param {string} clusterId - The caller-chosen ID for the cluster.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster is created.
 * @param {string} networkId - The VPC network ID attached to the cluster.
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
        password: 'example-password',
      },
    };

    const request = {
      parent,
      clusterId,
      cluster,
    };

    // CreateCluster is a long-running operation; wait for operation completion.
    const [operation] = await client.createCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster created successfully: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: cluster ${clusterId} already exists in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.RESOURCE_EXHAUSTED) {
      console.error(`error: resource quota exceeded for cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for cluster ${clusterId} in project ${projectId}, location ${locationId}, network ${networkId}: ${err.message}`);
    } else {
      console.error(`error: failed to create cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createCluster };
// [END alloydb_v1alpha_alloydbadmin_cluster_create]