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

// [START managedkafka_v1_managedkafkaconnect_connectcluster_update]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaConnectClient();

/**
 * Updates a Kafka Connect cluster's labels.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Kafka Connect cluster is deployed.
 * @param {string} connectClusterId - The ID of the Kafka Connect cluster to update.
 */
async function updateConnectCluster(projectId, locationId, connectClusterId) {
  try {
    const connectCluster = {
      name: `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}`,
      labels: {
        environment: 'staging',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const [operation] = await client.updateConnectCluster({
      connectCluster,
      updateMask,
    });
    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Updated Connect cluster: ${response.name}`);
    if (response.createTime) {
      console.log(`Create time: ${JSON.stringify(response.createTime)}`);
    }
    if (response.labels) {
      console.log(`Labels: ${JSON.stringify(response.labels)}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Connect cluster ${connectClusterId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument updating Connect cluster ${connectClusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed updating Connect cluster ${connectClusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to update Connect cluster ${connectClusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateConnectCluster };
// [END managedkafka_v1_managedkafkaconnect_connectcluster_update]