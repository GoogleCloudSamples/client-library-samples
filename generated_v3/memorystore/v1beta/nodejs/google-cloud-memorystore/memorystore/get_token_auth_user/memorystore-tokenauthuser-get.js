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

// [START memorystore_v1beta_memorystore_tokenauthuser_get]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;

const client = new MemorystoreClient();

/**
 * Retrieves a token auth user for a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - The caller-chosen identifier of the Memorystore instance (for example, 'example-instance-id').
 * @param {string} tokenAuthUserId - The caller-chosen identifier of the TokenAuthUser (for example, 'example-tokenauthuser-id').
 */
async function getTokenAuthUser(projectId, locationId, instanceId, tokenAuthUserId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}`;
    const request = {
      name,
    };

    const [tokenAuthUser] = await client.getTokenAuthUser(request);
    console.log(`Retrieved token auth user: ${tokenAuthUser.name}`);
  } catch (err) {
    console.error(
      `error: getTokenAuthUser failed for project=${projectId} location=${locationId} instance=${instanceId} tokenAuthUser=${tokenAuthUserId} code=${err.code}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getTokenAuthUser };
// [END memorystore_v1beta_memorystore_tokenauthuser_get]