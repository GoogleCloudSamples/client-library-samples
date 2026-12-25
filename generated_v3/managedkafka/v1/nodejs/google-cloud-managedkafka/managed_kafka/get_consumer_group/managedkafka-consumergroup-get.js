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

// [START managedkafka_v1_managedkafka_consumergroup_get]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Retrieves a specified Managed Kafka consumer group.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Kafka cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the Apache Kafka cluster (for example, 'example-cluster').
 * @param {string} consumerGroupId - The ID of the consumer group (for example, 'example-consumer-group').
 */
async function getConsumerGroup(projectId, locationId, clusterId, consumerGroupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/consumerGroups/${consumerGroupId}`;

    const request = {
      name,
    };

    const [consumerGroup] = await client.getConsumerGroup(request);

    console.log(`Consumer group name: ${consumerGroup.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Consumer group not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, consumerGroupId=${consumerGroupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing consumer group (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, consumerGroupId=${consumerGroupId}): ${err.message}`);
    } else {
      console.error(`error: Error retrieving consumer group (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, consumerGroupId=${consumerGroupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getConsumerGroup };
// [END managedkafka_v1_managedkafka_consumergroup_get]