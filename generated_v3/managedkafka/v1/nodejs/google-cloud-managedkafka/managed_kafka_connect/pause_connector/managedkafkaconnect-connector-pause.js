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

// [START managedkafka_v1_managedkafkaconnect_pause_connector]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');

/**
 * Pauses a connector in an existing Managed Service for Apache Kafka Connect cluster.
 *
 * @param {string} projectId - The Google Cloud project ID where the Connect cluster and connector are located.
 * @param {string} locationId - The Google Cloud region where the Connect cluster is located (for example, 'us-central1').
 * @param {string} connectClusterId - The identifier of the existing Connect cluster (for example, 'example-connect-cluster').
 * @param {string} connectorId - The identifier of the connector to pause (for example, 'example-connector').
 */
async function pauseConnector(projectId, locationId, connectClusterId, connectorId) {
  const client = new ManagedKafkaConnectClient();

  const name = `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}/connectors/${connectorId}`;

  try {
    const request = {
      name,
    };

    await client.pauseConnector(request);
    console.log(`Paused connector: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to pause connector ${connectorId} in connect cluster ${connectClusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {pauseConnector};
// [END managedkafka_v1_managedkafkaconnect_pause_connector]