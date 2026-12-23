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

// [START managedkafka_v1_managedkafka_topic_get]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');

const client = new ManagedKafkaClient();

/**
 * Retrieves the properties of an Apache Kafka topic.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterId - ID of the Cluster (for example, 'example-cluster-id')
 * @param {string} topicId - ID of the Topic (for example, 'example-topic-id')
 */
async function getTopic(projectId, locationId, clusterId, topicId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/topics/${topicId}`;

    // Request the topic resource from Managed Service for Apache Kafka
    const [topic] = await client.getTopic({name});

    console.log(`Topic name: ${topic.name}`);
    console.log(`Partition count: ${topic.partitionCount}`);
    console.log(`Replication factor: ${topic.replicationFactor}`);
  } catch (err) {
    console.error(
      `error: failed to get topic ${topicId} in cluster ${clusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getTopic };
// [END managedkafka_v1_managedkafka_topic_get]