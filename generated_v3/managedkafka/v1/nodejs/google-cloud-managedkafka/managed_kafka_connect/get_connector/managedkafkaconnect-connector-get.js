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

// [START managedkafka_v1_managedkafkaconnect_connector_get]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaConnectClient();

/**
 * Retrieves a connector in a Managed Service for Apache Kafka Connect cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Kafka Connect cluster is located (for example, 'us-central1').
 * @param {string} connectClusterId - The Connect cluster identifier.
 * @param {string} connectorId - The connector identifier.
 */
async function getConnector(projectId, locationId, connectClusterId, connectorId) {
  const name = `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}/connectors/${connectorId}`;

  try {
    const [response] = await client.getConnector({name});
    console.log(`Connector retrieved: ${response.name}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Connector not found for project=${projectId}, location=${locationId}, connectCluster=${connectClusterId}, connector=${connectorId}: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing connector for project=${projectId}, location=${locationId}, connectCluster=${connectClusterId}, connector=${connectorId}: ${name}`);
    } else {
      console.error(`error: API error retrieving connector for project=${projectId}, location=${locationId}, connectCluster=${connectClusterId}, connector=${connectorId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getConnector };
// [END managedkafka_v1_managedkafkaconnect_connector_get]