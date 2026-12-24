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

// [START networksecurity_v1_networksecurity_authzpolicy_delete]
'use strict';

const {v1} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const client = new v1.NetworkSecurityClient();

/**
 * Use the deleteAuthzPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} authzPolicyId - The user-provided identifier of the existing AuthzPolicy to delete (for example, 'example-authz-policy').
 */
async function deleteAuthzPolicy(projectId, locationId, authzPolicyId) {
  try {
    const name = client.authzPolicyPath(projectId, locationId, authzPolicyId);

    const [operation] = await client.deleteAuthzPolicy({
      name,
    });

    // DeleteAuthzPolicy returns a long-running operation that must be awaited.
    await operation.promise();

    console.log(`Deleted authorization policy: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Authorization policy not found: ${authzPolicyId}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while attempting to delete authorization policy: ${authzPolicyId}`);
    } else {
      console.error(`Error deleting authorization policy: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAuthzPolicy };
// [END networksecurity_v1_networksecurity_authzpolicy_delete]