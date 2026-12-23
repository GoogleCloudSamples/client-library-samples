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

// [START memorystore_v1beta_memorystore_tokenauthuser_delete]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;

const client = new MemorystoreClient({fallback: true});

/**
 * Deletes a token auth user for a token-based auth enabled Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the instance is located (for example, 'us-central1').
 * @param {string} instanceId - The ID of the Memorystore instance (for example, 'example-instance').
 * @param {string} tokenAuthUserId - The ID of the token auth user to delete (for example, 'example-user').
 */
async function deleteTokenAuthUser(projectId, locationId, instanceId, tokenAuthUserId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}`;

  try {
    const [operation] = await client.deleteTokenAuthUser({name});
    await operation.promise();

    console.log(`Deleted token auth user: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete token auth user ${name} (project=${projectId}, location=${locationId}, instance=${instanceId}, tokenAuthUser=${tokenAuthUserId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteTokenAuthUser };
// [END memorystore_v1beta_memorystore_tokenauthuser_delete]