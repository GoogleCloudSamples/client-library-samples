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

// [START managedkafka_v1_managedkafka_topic_update]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Updates an Apache Kafka topic in an existing Managed Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Managed Kafka cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the Managed Kafka cluster containing the topic.
 * @param {string} topicId - The ID of the Kafka topic to update.
 */
async function updateTopic(projectId, locationId, clusterId, topicId) {
  try {
    const updateMask = {
      paths: ['configs'],
    };
    const topic = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/topics/${topicId}`,
      configs: {
        'cleanup.policy': 'compact',
      },
    };

    const [response] = await client.updateTopic({
      topic,
      updateMask,
    });

    console.log(`Updated topic: ${response.name}`);
    console.log(`Partition count: ${response.partitionCount}`);
    console.log(`Replication factor: ${response.replicationFactor}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, topic=${topicId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument (project=${projectId}, location=${locationId}, cluster=${clusterId}, topic=${topicId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: precondition failed (project=${projectId}, location=${locationId}, cluster=${clusterId}, topic=${topicId}): ${err.message}`
      );
    } else {
      console.error(
        `error: managed kafka api error (project=${projectId}, location=${locationId}, cluster=${clusterId}, topic=${topicId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateTopic };
// [END managedkafka_v1_managedkafka_topic_update]