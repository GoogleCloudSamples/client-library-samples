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

// [START managedkafka_v1_managedkafka_topic_create]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Creates a topic in a Managed Service for Apache Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Kafka cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the Kafka cluster where the topic is created (for example, 'example-cluster-id').
 * @param {string} topicId - The ID to use for the topic (for example, 'example-topic-id').
 */
async function createTopic(projectId, locationId, clusterId, topicId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const topic = {
      partitionCount: 3,
      replicationFactor: 3,
    };

    const [response] = await client.createTopic({
      parent,
      topicId,
      topic,
    });

    console.log(`Created topic: ${response.name}`);
    console.log(`Partition count: ${response.partitionCount}`);
    console.log(`Replication factor: ${response.replicationFactor}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: topic ${topicId} already exists in cluster ${clusterId} (project=${projectId}, location=${locationId}):`, err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster ${clusterId} was not found (project=${projectId}, location=${locationId}):`, err.message);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for topic ${topicId} in cluster ${clusterId} (project=${projectId}, location=${locationId}):`, err.message);
    } else {
      console.error(`error: createTopic failed for topic ${topicId} in cluster ${clusterId} (project=${projectId}, location=${locationId}) with code ${err.code}:`, err.message || err);
    }
    throw err;
  }
}

module.exports = { createTopic };
// [END managedkafka_v1_managedkafka_topic_create]