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

// [START memorystore_v1beta_memorystore_authtokens_list]
'use strict';

const {v1beta} = require('@google-cloud/memorystore');

const client = new v1beta.MemorystoreClient({fallback: true});

/**
 * Lists auth tokens for a Memorystore token auth user.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Memorystore instance is located (for example, 'us-central1').
 * @param {string} instanceId - ID of the Memorystore instance with token-based authorization enabled (for example, 'example-instance').
 * @param {string} tokenAuthUserId - Identifier of the token auth user (for example, 'default-user').
 */
async function listAuthTokens(projectId, locationId, instanceId, tokenAuthUserId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/tokenAuthUsers/${tokenAuthUserId}`;
    const request = {
      parent,
    };

    const [authTokens] = await client.listAuthTokens(request);
    console.log(`Retrieved ${authTokens.length} auth token(s).`);
    for (const token of authTokens) {
      const createTime = token.createTime?.seconds ?? '';
      console.log(`Create time: ${createTime}, Name: ${token.name}, State: ${token.state}`);
    }
  } catch (err) {
    console.error(
      `error: listAuthTokens failed (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUserId=${tokenAuthUserId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { listAuthTokens };
// [END memorystore_v1beta_memorystore_authtokens_list]