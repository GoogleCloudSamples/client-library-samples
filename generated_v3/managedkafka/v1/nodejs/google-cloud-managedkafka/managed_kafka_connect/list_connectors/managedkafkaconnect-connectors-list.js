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

// [START managedkafka_v1_managedkafkaconnect_connectors_list]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

/**
 * Lists Kafka Connect connectors in a given Kafka Connect cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} connectClusterId - The ID of the Kafka Connect cluster (for example, 'example-cluster-id').
 */
async function listConnectors(projectId, locationId, connectClusterId) {
  // Instantiates the Managed Kafka Connect client.
  const client = new ManagedKafkaConnectClient();

  const parent = `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}`;

  try {
    const [connectors] = await client.listConnectors({parent});

    if (connectors.length === 0) {
      console.log(`No connectors found in Connect cluster ${connectClusterId}.`);
    } else {
      for (const connector of connectors) {
        console.log(`Connector: ${connector.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Connect cluster not found (projectId=${projectId}, locationId=${locationId}, connectClusterId=${connectClusterId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied listing connectors (projectId=${projectId}, locationId=${locationId}, connectClusterId=${connectClusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to list connectors (projectId=${projectId}, locationId=${locationId}, connectClusterId=${connectClusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listConnectors };
// [END managedkafka_v1_managedkafkaconnect_connectors_list]