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

// [START managedkafka_v1_managedkafkaconnect_resume_connector]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaConnectClient();

/**
 * Resumes a paused Kafka Connect connector.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Connect cluster and connector are provisioned (for example, 'us-central1').
 * @param {string} connectClusterId - The caller-chosen ID of the Connect cluster (for example, 'example-cluster-id').
 * @param {string} connectorId - The caller-chosen ID of the connector to resume (for example, 'example-connector-id').
 */
async function resumeConnector(projectId, locationId, connectClusterId, connectorId) {
  try {
    // The Kafka Connect cluster and connector must already exist, and the connector must be in a PAUSED state.
    const name = `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}/connectors/${connectorId}`;

    await client.resumeConnector({
      name,
    });

    console.log(`Resumed connector: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: connector not found (projectId=${projectId}, locationId=${locationId}, connectClusterId=${connectClusterId}, connectorId=${connectorId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: connector precondition failed (projectId=${projectId}, locationId=${locationId}, connectClusterId=${connectClusterId}, connectorId=${connectorId}): ${err.message}`);
    } else {
      console.error(`error: failed to resume connector (projectId=${projectId}, locationId=${locationId}, connectClusterId=${connectClusterId}, connectorId=${connectorId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { resumeConnector };
// [END managedkafka_v1_managedkafkaconnect_resume_connector]