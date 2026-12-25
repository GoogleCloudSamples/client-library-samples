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

// [START iap_v1_identityawareproxyadminservice_iampolicy_get]
'use strict';

const {IdentityAwareProxyAdminServiceClient} = require('@google-cloud/iap');
const {status} = require('@grpc/grpc-js');

const client = new IdentityAwareProxyAdminServiceClient();

/**
 * Use the getIamPolicy method
 *
 * @param {string} resource - The resource name of the Identity-Aware Proxy (IAP) protected resource for which to retrieve the IAM policy (for example, 'projects/{project_id}/iap_web' or 'projects/{project_id}/iap_tunnel/locations/{location_id}').
 */
async function getIamPolicy(resource) {
  try {
    const [policy] = await client.getIamPolicy({resource});

    console.log(`Retrieved IAM policy for: ${resource}`);
    if (policy.bindings && policy.bindings.length > 0) {
      for (const binding of policy.bindings) {
        console.log(`Role: ${binding.role}`);
        console.log(`Members: ${binding.members ? binding.members.join(', ') : 'None'}`);
      }
    } else {
      console.log('No IAM bindings found on this resource.');
    }

    return policy;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found: ${resource}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied retrieving IAM policy for: ${resource}`);
    } else {
      console.error(`API error (code ${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getIamPolicy };
// [END iap_v1_identityawareproxyadminservice_iampolicy_get]