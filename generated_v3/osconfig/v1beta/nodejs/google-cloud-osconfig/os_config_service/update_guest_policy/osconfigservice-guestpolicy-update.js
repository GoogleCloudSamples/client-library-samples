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

// [START osconfig_v1beta_osconfigservice_guestpolicy_update]

const {OsConfigServiceClient} = require('@google-cloud/os-config').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new OsConfigServiceClient();

/**
 * Updates an existing guest policy in the specified project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} guestPolicyId - The logical ID of the guest policy to update.
 */
async function updateGuestPolicy(projectId, guestPolicyId) {
  try {
    const guestPolicy = {
      name: `projects/${projectId}/guestPolicies/${guestPolicyId}`,
      description: 'Updated guest policy description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      guestPolicy,
      updateMask,
    };

    const [response] = await client.updateGuestPolicy(request);
    console.log(`Updated guest policy: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the guest policy exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateGuestPolicy failed for guest policy ${guestPolicyId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END osconfig_v1beta_osconfigservice_guestpolicy_update]

module.exports = { updateGuestPolicy };