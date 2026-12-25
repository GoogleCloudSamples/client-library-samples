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

// [START memorystore_v1beta_memorystore_add_token_auth_user]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient();

/**
 * Adds a token authorization user to an existing Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} tokenAuthUser - Caller-chosen identifier for the token auth user (for example, 'example-user')
 */
async function addTokenAuthUser(projectId, locationId, instanceId, tokenAuthUser) {
  try {
    const instance = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const [operation] = await client.addTokenAuthUser({
      instance,
      tokenAuthUser,
    });

    const [response] = await operation.promise();
    console.log(`Added token auth user ${tokenAuthUser} to instance ${response.name || instance}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: token auth user already exists (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUser=${tokenAuthUser}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUser=${tokenAuthUser}): ${err.message}`);
    } else {
      console.error(`error: addTokenAuthUser failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, tokenAuthUser=${tokenAuthUser}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { addTokenAuthUser };
// [END memorystore_v1beta_memorystore_add_token_auth_user]