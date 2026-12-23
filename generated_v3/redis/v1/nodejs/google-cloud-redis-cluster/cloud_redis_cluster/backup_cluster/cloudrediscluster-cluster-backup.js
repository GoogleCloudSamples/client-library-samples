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

// [START redis_v1_cloudrediscluster_backup_cluster]
'use strict';

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClusterClient();

/**
 * Use the backupCluster method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterId - The ID of the Redis cluster. Caller-chosen when the cluster was created; retrieve from an existing cluster or list response.
 */
async function backupCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
    };

    // BackupCluster initiates a long-running operation.
    const [operation] = await client.backupCluster(request);
    const [response] = await operation.promise();

    console.log(`Cluster backup completed: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Cluster is not in an active state (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: Failed to back up cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { backupCluster };
// [END redis_v1_cloudrediscluster_backup_cluster]