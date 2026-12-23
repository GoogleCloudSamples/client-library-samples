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

// [START memorystore_v1beta_memorystore_finish_migration]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Completes an active migration for a Memorystore instance.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} instanceId - Caller-chosen ID of the target Memorystore instance (for example, 'example-instance').
 * @param {boolean} force - Set to true to bypass replication offset check, or false to wait for synchronization.
 */
async function finishMigration(projectId, locationId, instanceId, force) {
  const client = new MemorystoreClient();

  try {
    const name = client.instancePath(projectId, locationId, instanceId);

    const request = {
      name,
      force,
    };

    // FinishMigration is a long-running operation; wait for it to complete.
    const [operation] = await client.finishMigration(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.engineVersion) {
      console.log(`Engine Version: ${response.engineVersion}`);
    }
    if (response.shardCount !== undefined) {
      console.log(`Shard Count: ${response.shardCount}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance not found (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failed to finish migration (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { finishMigration };
// [END memorystore_v1beta_memorystore_finish_migration]