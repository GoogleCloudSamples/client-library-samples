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

// [START managedkafka_v1_managedkafka_cluster_create]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Creates a Managed Service for Apache Kafka cluster.
 *
 * @param {string} projectId The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId The Google Cloud region where the cluster is located (for example, 'us-central1').
 * @param {string} clusterId The ID to use for the cluster, which forms the final component of the cluster resource name. Must be 1-63 characters, start with a lowercase letter, and contain only lowercase letters, numbers, and hyphens.
 */
async function createCluster(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const networkConfig = {
      subnet: `projects/${projectId}/regions/${locationId}/subnetworks/default`,
    };
    const accessConfig = {
      networkConfigs: [networkConfig],
    };
    const gcpConfig = {
      accessConfig,
    };
    const capacityConfig = {
      vcpuCount: 3,
      memoryBytes: 3221225472,
    };
    const cluster = {
      capacityConfig,
      gcpConfig,
    };

    const [operation] = await client.createCluster({
      parent,
      clusterId,
      cluster,
    });

    const [response] = await operation.promise();
    console.log(`Cluster created successfully: ${response.name}`);
  } catch (err) {
    if (err.code === status.RESOURCE_EXHAUSTED) {
      console.error(`error: resource exhausted creating cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: cluster ${clusterId} already exists in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument creating cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied creating cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: API error (${err.code}) creating cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createCluster };
// [END managedkafka_v1_managedkafka_cluster_create]