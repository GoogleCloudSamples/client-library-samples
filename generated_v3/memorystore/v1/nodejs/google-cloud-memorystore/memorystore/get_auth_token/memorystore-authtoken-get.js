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

// [START memorystore_v1_memorystore_authtoken_get]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: true});

/**
 * Gets a Memorystore auth token.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} instanceId - Caller-assigned ID of the Memorystore instance (for example, 'example-instance-id').
 * @param {string} tokenAuthUserId - Caller-assigned ID of the token auth user (for example, 'example-tokenauthuser-id').
 * @param {string} authTokenId - Server-generated ID of the auth token to retrieve (for example, 'example-authtoken-id').
 */
async function getAuthToken(projectId, locationId, instanceId, tokenAuthUserId, authTokenId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}/authTokens/${authTokenId}`;
    const request = {
      name,
    };

    const [response] = await client.getAuthToken(request);
    console.log(`Create time: ${response.createTime ? JSON.stringify(response.createTime) : 'N/A'}`);
    console.log(`Name: ${response.name}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to get auth token (project=${projectId}, location=${locationId}, instance=${instanceId}, user=${tokenAuthUserId}, token=${authTokenId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = { getAuthToken };
// [END memorystore_v1_memorystore_authtoken_get]