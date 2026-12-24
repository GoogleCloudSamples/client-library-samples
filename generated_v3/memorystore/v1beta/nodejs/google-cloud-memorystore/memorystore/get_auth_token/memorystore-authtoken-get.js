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

// [START memorystore_v1beta_memorystore_authtoken_get]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient();

/**
 * Retrieves an auth token for a token-based authentication Memorystore user.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Memorystore instance.
 * @param {string} instanceId - The ID of the Memorystore instance.
 * @param {string} tokenAuthUserId - The ID of the token auth user.
 * @param {string} authTokenId - The ID of the auth token to retrieve.
 */
async function getAuthToken(projectId, locationId, instanceId, tokenAuthUserId, authTokenId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}/authTokens/${authTokenId}`;
    const [response] = await client.getAuthToken({name});
    console.log(`Resource ID: ${response.name}`);
    console.log(`Create Time: ${response.createTime ? response.createTime.seconds : ''}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: auth token not found (project=${projectId}, location=${locationId}, instance=${instanceId}, user=${tokenAuthUserId}, token=${authTokenId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing auth token (project=${projectId}, location=${locationId}, instance=${instanceId}, user=${tokenAuthUserId}, token=${authTokenId}): ${err.message}`);
    } else {
      console.error(`error: failed to retrieve auth token (project=${projectId}, location=${locationId}, instance=${instanceId}, user=${tokenAuthUserId}, token=${authTokenId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAuthToken };
// [END memorystore_v1beta_memorystore_authtoken_get]
