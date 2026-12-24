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

// [START osconfig_v1beta_osconfigservice_guestpolicy_delete]
'use strict';

const {OsConfigServiceClient} = require('@google-cloud/os-config').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new OsConfigServiceClient();

/**
 * Deletes an OS Config guest policy.
 *
 * @param {string} guestPolicyId - The ID of the guest policy to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteGuestPolicy(guestPolicyId, projectId) {
  try {
    const name = `projects/${projectId}/guestPolicies/${guestPolicyId}`;
    const request = {
      name,
    };

    await client.deleteGuestPolicy(request);
    console.log(`Successfully deleted guest policy: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: guest policy not found (projectId=${projectId}, guestPolicyId=${guestPolicyId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting guest policy (projectId=${projectId}, guestPolicyId=${guestPolicyId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete guest policy (projectId=${projectId}, guestPolicyId=${guestPolicyId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteGuestPolicy };
// [END osconfig_v1beta_osconfigservice_guestpolicy_delete]