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

// [START memorystore_v1beta_memorystore_tokenauthusers_list]
'use strict';

const {v1beta} = require('@google-cloud/memorystore');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.MemorystoreClient();

/**
 * Lists token authorization users for a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the target Memorystore instance with token-based authorization enabled (for example, 'example-instance').
 */
async function listTokenAuthUsers(projectId, locationId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      parent,
    };

    const [tokenAuthUsers] = await client.listTokenAuthUsers(request);

    for (const user of tokenAuthUsers) {
      console.log(`Token auth user: ${user.name} (state: ${user.state})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Memorystore instance not found (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing token auth users (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list token auth users (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listTokenAuthUsers };
// [END memorystore_v1beta_memorystore_tokenauthusers_list]