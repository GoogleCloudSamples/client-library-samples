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

// [START memorystore_v1_memorystore_authtokens_list]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: 'rest'});

/**
 * Lists auth tokens for a token auth user on a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Memorystore instance is located (for example, 'us-central1').
 * @param {string} instanceId - Caller-chosen ID of the Memorystore instance (for example, 'example-instance-id'). The instance must have token-based authorization enabled.
 * @param {string} tokenAuthUserId - Caller-chosen ID of the token auth user (for example, 'example-user-id').
 */
async function listAuthTokens(projectId, locationId, instanceId, tokenAuthUserId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}`;

    const [tokens] = await client.listAuthTokens({parent});

    for (const token of tokens) {
      console.log(`Auth token: ${token.name}`);
      if (token.state) {
        console.log(`  State: ${token.state}`);
      }
    }
  } catch (err) {
    console.error(
      `error: listAuthTokens failed for project=${projectId} location=${locationId} instance=${instanceId} tokenAuthUser=${tokenAuthUserId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listAuthTokens };
// [END memorystore_v1_memorystore_authtokens_list]