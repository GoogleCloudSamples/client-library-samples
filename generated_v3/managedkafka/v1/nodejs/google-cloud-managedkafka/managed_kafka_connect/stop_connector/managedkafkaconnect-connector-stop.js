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

// [START managedkafka_v1_managedkafkaconnect_stop_connector]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaConnectClient();

/**
 * Stops a Managed Kafka connector.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} connectClusterId - ID of the ConnectCluster (for example, 'example-connectcluster-id')
 * @param {string} connectorId - ID of the Connector (for example, 'example-connector-id')
 */
async function stopConnector(projectId, locationId, connectClusterId, connectorId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}/connectors/${connectorId}`;

    const [response] = await client.stopConnector({name});
    console.log(`Stopped connector: ${name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Connector not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Connector cannot be stopped in its current state: ${err.message}`);
    } else {
      console.error(`Failed to stop connector: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { stopConnector };
// [END managedkafka_v1_managedkafkaconnect_stop_connector]