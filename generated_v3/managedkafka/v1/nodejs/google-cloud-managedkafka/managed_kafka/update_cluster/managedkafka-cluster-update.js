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

// [START managedkafka_v1_managedkafka_cluster_update]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');

const client = new ManagedKafkaClient();

/**
 * Updates an existing Managed Service for Apache Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the Kafka cluster (for example, us-central1).
 * @param {string} clusterId - The ID of the Kafka cluster to update.
 */
async function updateCluster(projectId, locationId, clusterId) {
  try {
    const updateMask = {
      paths: ['labels'],
    };
    const cluster = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`,
      labels: {
        env: 'testing',
      },
    };

    const [operation] = await client.updateCluster({
      cluster,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Cluster updated: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Create Time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels || {})}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(`error: failed to update cluster ${clusterId} in ${projectId}/${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { updateCluster };
// [END managedkafka_v1_managedkafka_cluster_update]