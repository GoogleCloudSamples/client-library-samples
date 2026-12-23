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

// [START memorystore_v1_memorystore_tokenauthuser_delete]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient();

/**
 * Deletes a token auth user from a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - The caller-chosen ID of the Memorystore instance (for example, 'example-instance-id').
 * @param {string} tokenAuthUserId - The caller-chosen ID of the TokenAuthUser (for example, 'example-tokenauthuser-id').
 */
async function deleteTokenAuthUser(projectId, locationId, instanceId, tokenAuthUserId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}`;
  try {
    const request = {
      name,
    };

    const [operation] = await client.deleteTokenAuthUser(request);
    await operation.promise();

    console.log(`Deleted TokenAuthUser: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TokenAuthUser not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUserId=${tokenAuthUserId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUserId=${tokenAuthUserId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error deleting TokenAuthUser (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUserId=${tokenAuthUserId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { deleteTokenAuthUser };
// [END memorystore_v1_memorystore_tokenauthuser_delete]