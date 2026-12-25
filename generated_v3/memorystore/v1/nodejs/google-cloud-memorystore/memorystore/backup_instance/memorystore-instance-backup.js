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

// [START memorystore_v1_memorystore_backup_instance]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient({fallback: true});

/**
 * Create a backup of a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Memorystore instance (for example, 'us-central1').
 * @param {string} instanceId - The ID of the Memorystore instance to back up.
 */
async function backupInstance(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    // Initiates the backup operation and waits for completion
    const [operation] = await client.backupInstance({name});
    const [response] = await operation.promise();

    console.log(`Backup completed for instance: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Create Time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Engine Version: ${response.engineVersion}`);
    console.log(`Shard Count: ${response.shardCount}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: Memorystore instance ${instanceId} not found in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION || err.code === 400 || err.code === 412) {
      console.error(`error: Memorystore instance ${instanceId} in ${projectId}/${locationId} is not in an active state: ${err.message}`);
    } else {
      console.error(`error: failed to back up Memorystore instance ${instanceId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { backupInstance };
// [END memorystore_v1_memorystore_backup_instance]