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

// [START memorystore_v1_memorystore_add_auth_token]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: 'rest'});

/**
 * Adds an auth token to a token auth user in a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance resides.
 * @param {string} instanceId - The ID of the Memorystore instance.
 * @param {string} tokenAuthUserId - The identifier of the token auth user.
 */
async function addAuthToken(projectId, locationId, instanceId, tokenAuthUserId) {
  try {
    const tokenAuthUser = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}`;
    // The server generates the token string and manages creation time.
    const authToken = {};

    const [operation] = await client.addAuthToken({
      tokenAuthUser,
      authToken,
    });

    const [response] = await operation.promise();
    console.log(`Added auth token to ${tokenAuthUser}.`);
    if (response && response.name) {
      console.log(`Resource ID: ${response.name}`);
    }
    if (response && response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to add auth token for project=${projectId} location=${locationId} instance=${instanceId} tokenAuthUser=${tokenAuthUserId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { addAuthToken };
// [END memorystore_v1_memorystore_add_auth_token]