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

// [START memorystore_v1_memorystore_add_token_auth_user]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: 'rest'});

/**
 * Adds a token auth user to a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} instanceId - The ID of the existing Memorystore instance (for example, 'example-instance-id').
 * @param {string} tokenAuthUser - Caller-chosen name of the token auth user to add (for example, 'example-user').
 */
async function addTokenAuthUser(projectId, locationId, instanceId, tokenAuthUser) {
  try {
    const instance = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      instance,
      tokenAuthUser,
    };

    // AddTokenAuthUser initiates a long-running operation.
    const [operation] = await client.addTokenAuthUser(request);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Authorization Mode: ${response.authorizationMode}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(`error: Failed to add token auth user ${tokenAuthUser} to instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { addTokenAuthUser };
// [END memorystore_v1_memorystore_add_token_auth_user]