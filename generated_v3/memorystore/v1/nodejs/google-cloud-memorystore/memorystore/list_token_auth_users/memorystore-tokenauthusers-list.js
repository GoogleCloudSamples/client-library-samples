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

// [START memorystore_v1_memorystore_tokenauthusers_list]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: true});

/**
 * Lists token auth users for a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Memorystore instance.
 * @param {string} locationId - The Google Cloud region where the Memorystore instance resides (for example, 'us-central1').
 * @param {string} instanceId - The identifier of the Memorystore instance.
 */
async function listTokenAuthUsers(projectId, locationId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      parent,
    };

    const [tokenAuthUsers] = await client.listTokenAuthUsers(request);

    console.log(`Retrieved token auth users for instance: ${instanceId}`);
    for (const tokenAuthUser of tokenAuthUsers) {
      console.log(`- Name: ${tokenAuthUser.name}, State: ${tokenAuthUser.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list token auth users for project=${projectId}, location=${locationId}, instance=${instanceId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { listTokenAuthUsers };
// [END memorystore_v1_memorystore_tokenauthusers_list]