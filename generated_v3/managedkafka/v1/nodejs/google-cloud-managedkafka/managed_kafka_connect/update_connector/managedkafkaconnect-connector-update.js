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

// [START managedkafka_v1_managedkafkaconnect_connector_update]
'use strict';

const {ManagedKafkaConnectClient} = require('@google-cloud/managedkafka');

/**
 * Updates a Managed Service for Apache Kafka Connect connector.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Kafka Connect cluster resides.
 * @param {string} connectClusterId - The ID of the Kafka Connect cluster.
 * @param {string} connectorId - The ID of the connector to update.
 */
async function updateConnector(projectId, locationId, connectClusterId, connectorId) {
  const client = new ManagedKafkaConnectClient();

  try {
    const connector = {
      name: `projects/${projectId}/locations/${locationId}/connectClusters/${connectClusterId}/connectors/${connectorId}`,
      configs: {
        'connector.class': 'org.apache.kafka.connect.mirror.MirrorHeartbeatConnector',
        'tasks.max': '1',
        'source.cluster.alias': 'example-source',
        'target.cluster.alias': 'example-target',
      },
      taskRestartPolicy: {
        minimumBackoff: {seconds: 60},
        maximumBackoff: {seconds: 1800},
      },
    };
    const updateMask = {
      paths: ['configs', 'task_restart_policy'],
    };

    const request = {
      connector,
      updateMask,
    };

    const [response] = await client.updateConnector(request);

    console.log(`Connector updated: ${response.name}`);
    console.log(`State: ${response.state}`);
    if (response.taskRestartPolicy) {
      console.log(
        `Maximum Backoff Seconds: ${response.taskRestartPolicy.maximumBackoff?.seconds ?? 'N/A'}`,
      );
      console.log(
        `Minimum Backoff Seconds: ${response.taskRestartPolicy.minimumBackoff?.seconds ?? 'N/A'}`,
      );
    }
  } catch (err) {
    console.error(
      `error: failed to update connector project_id=${projectId} location=${locationId} connect_cluster_id=${connectClusterId} connector_id=${connectorId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = {updateConnector};
// [END managedkafka_v1_managedkafkaconnect_connector_update]