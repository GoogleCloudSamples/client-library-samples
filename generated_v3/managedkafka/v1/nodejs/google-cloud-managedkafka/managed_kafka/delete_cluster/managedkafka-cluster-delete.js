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

// [START managedkafka_v1_managedkafka_cluster_delete]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Deletes a Managed Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Managed Kafka cluster (for example, 'us-central1').
 * @param {string} clusterId - The ID of the Managed Kafka cluster to delete.
 */
async function deleteCluster(projectId, locationId, clusterId) {
  try {
    const name = client.clusterPath(projectId, locationId, clusterId);

    // DeleteCluster is a long-running operation; wait for it to complete.
    const [operation] = await client.deleteCluster({name});
    console.log(`Deletion initiated for operation: ${operation.name}`);

    await operation.promise();
    console.log(`Cluster deleted: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster not found (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: cluster deletion precondition failed (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete cluster (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCluster };
// [END managedkafka_v1_managedkafka_cluster_delete]