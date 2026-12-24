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

// [START memorystore_v1beta_memorystore_authtoken_delete]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;

const client = new MemorystoreClient({fallback: 'rest'});

/**
 * Deletes an auth token for a token auth user on a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} tokenAuthUserId - ID of the TokenAuthUser (for example, 'example-tokenauthuser-id')
 * @param {string} authTokenId - Identifier of the auth token to delete (for example, 'example-auth-token-id'). Read from an existing AuthToken resource name.
 */
async function deleteAuthToken(projectId, locationId, instanceId, tokenAuthUserId, authTokenId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}/authTokens/${authTokenId}`;

    const [operation] = await client.deleteAuthToken({name});
    await operation.promise();

    console.log(`Deleted auth token: ${name}`);
  } catch (err) {
    console.error(`error: failed to delete auth token ${authTokenId} for user ${tokenAuthUserId} in instance ${instanceId} (project=${projectId}, location=${locationId}): ${err.message}`);
    throw err;
  }
}

module.exports = { deleteAuthToken };
// [END memorystore_v1beta_memorystore_authtoken_delete]