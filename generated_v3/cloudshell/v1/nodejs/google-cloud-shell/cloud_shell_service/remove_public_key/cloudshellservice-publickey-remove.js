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

'use strict';

// [START cloudshell_v1_cloudshellservice_remove_public_key]

const {CloudShellServiceClient} = require('@google-cloud/shell');
const {status} = require('@grpc/grpc-js');

const client = new CloudShellServiceClient();

/**
 * Use the removePublicKey method
 *
 * @param {string} userId - The user identifier or email address to whom the environment belongs, such as 'me' for the currently authenticated user.
 * @param {string} environmentId - The Cloud Shell environment identifier, unique among the user's environments. Every Cloud Shell user has at least one environment with the ID 'default'.
 * @param {string} key - The public SSH key string to remove from the Cloud Shell environment.
 */
async function removePublicKey(userId, environmentId, key) {
  try {
    const environment = `users/${userId}/environments/${environmentId}`;

    const [operation] = await client.removePublicKey({
      environment,
      key,
    });
    await operation.promise();

    console.log(`Removed public key from environment: ${environment}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the key is registered: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: RemovePublicKey request failed for environment users/${userId}/environments/${environmentId}: ${err.message}`
    );
  }
}

// [END cloudshell_v1_cloudshellservice_remove_public_key]

module.exports = { removePublicKey };