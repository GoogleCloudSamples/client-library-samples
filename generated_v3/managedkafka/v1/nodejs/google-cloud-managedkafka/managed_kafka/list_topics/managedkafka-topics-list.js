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

// [START managedkafka_v1_managedkafka_topics_list]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Lists the topics in a Managed Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterId - The ID of the Apache Kafka cluster whose topics are listed.
 */
async function listTopics(projectId, locationId, clusterId) {
  try {
    const parent = client.clusterPath(projectId, locationId, clusterId);
    const [topics] = await client.listTopics({parent});

    for (const topic of topics) {
      console.log(`Topic: ${topic.name}`);
      console.log(`Partition count: ${topic.partitionCount}`);
      console.log(`Replication factor: ${topic.replicationFactor}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list topics (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listTopics };
// [END managedkafka_v1_managedkafka_topics_list]