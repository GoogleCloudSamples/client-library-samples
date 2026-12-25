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

// [START managedkafka_v1_managedkafkaconnect_connectcluster_create]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');

const client = new ManagedKafkaConnectClient();

/**
 * Creates a Managed Service for Apache Kafka Connect cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Kafka Connect cluster is located (for example, 'us-central1').
 * @param {string} connectClusterId - The caller-chosen ID for the Connect cluster, which becomes the final component of the cluster's name (for example, 'example-connect-cluster'). Must be 1-63 characters, matching regex `[a-z]([-a-z0-9]*[a-z0-9])?`.
 */
async function createConnectCluster(projectId, locationId, connectClusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const networkConfigs = [
      {
        primarySubnet: `projects/${projectId}/regions/${locationId}/subnetworks/example-subnet`,
      },
    ];

    const gcpConfig = {
      accessConfig: {
        networkConfigs,
      },
    };

    const capacityConfig = {
      vcpuCount: 3,
      memoryBytes: 3221225472,
    };

    const connectCluster = {
      kafkaCluster: `projects/${projectId}/locations/${locationId}/clusters/example-cluster`,
      capacityConfig,
      gcpConfig,
    };

    const [operation] = await client.createConnectCluster({
      parent,
      connectClusterId,
      connectCluster,
    });

    const [response] = await operation.promise();
    console.log(`Created Connect cluster: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    console.log(`Kafka Cluster: ${response.kafkaCluster}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: creating Connect cluster ${connectClusterId} in ${projectId}/${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createConnectCluster };
// [END managedkafka_v1_managedkafkaconnect_connectcluster_create]