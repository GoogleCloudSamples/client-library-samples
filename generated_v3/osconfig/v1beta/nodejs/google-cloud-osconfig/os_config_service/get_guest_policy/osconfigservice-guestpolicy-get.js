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

// [START osconfig_v1beta_osconfigservice_guestpolicy_get]
'use strict';

const {OsConfigServiceClient} = require('@google-cloud/os-config').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new OsConfigServiceClient();

/**
 * Retrieves an existing OS Config guest policy.
 *
 * @param {string} guestPolicyId - The identifier of the guest policy to retrieve (for example, 'example-guest-policy').
 * @param {string} projectId - The Google Cloud project ID hosting the guest policy.
 */
async function getGuestPolicy(guestPolicyId, projectId) {
  const name = `projects/${projectId}/guestPolicies/${guestPolicyId}`;

  try {
    const request = {
      name,
    };

    const [guestPolicy] = await client.getGuestPolicy(request);

    console.log(`Retrieved guest policy: ${guestPolicy.name}`);
    if (guestPolicy.description) {
      console.log(`Description: ${guestPolicy.description}`);
    }
    return guestPolicy;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Guest policy not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing guest policy: ${name}`);
    } else {
      console.error(`API error retrieving guest policy: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGuestPolicy };
// [END osconfig_v1beta_osconfigservice_guestpolicy_get]