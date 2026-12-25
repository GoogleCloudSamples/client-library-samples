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

// [START networksecurity_v1alpha1_networksecurity_authorizationpolicy_update]

const {NetworkSecurityClient} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new NetworkSecurityClient();

/**
 * Use the updateAuthorizationPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the AuthorizationPolicy, or 'global'.
 * @param {string} authorizationPolicyId - The ID of the AuthorizationPolicy to update.
 */
async function updateAuthorizationPolicy(projectId, locationId, authorizationPolicyId) {
  try {
    const authorizationPolicy = {
      name: `projects/${projectId}/locations/${locationId}/authorizationPolicies/${authorizationPolicyId}`,
      description: 'Updated authorization policy description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateAuthorizationPolicy({
      authorizationPolicy,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated authorization policy: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: UpdateAuthorizationPolicy failed for policy ${authorizationPolicyId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1alpha1_networksecurity_authorizationpolicy_update]

module.exports = { updateAuthorizationPolicy };