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

// [START memorystore_v1beta_memorystore_instance_update]
'use strict';

const {v1beta} = require('@google-cloud/memorystore');

const client = new v1beta.MemorystoreClient();

/**
 * Updates labels on an existing Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located.
 * @param {string} instanceId - The identifier of the Memorystore instance to update.
 */
async function updateInstance(projectId, locationId, instanceId) {
  try {
    const instance = {
      name: `projects/${projectId}/locations/${locationId}/instances/${instanceId}`,
      labels: {
        environment: 'production',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const [operation] = await client.updateInstance({
      instance,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Instance updated: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels || {})}`);
    console.log(`Shard Count: ${response.shardCount}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: Failed to update Memorystore instance (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {updateInstance};
// [END memorystore_v1beta_memorystore_instance_update]