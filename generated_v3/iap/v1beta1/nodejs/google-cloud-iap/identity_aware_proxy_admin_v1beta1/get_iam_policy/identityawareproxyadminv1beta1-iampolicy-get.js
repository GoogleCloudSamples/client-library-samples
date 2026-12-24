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

// [START iap_v1beta1_identityawareproxyadminv1beta1_iampolicy_get]
'use strict';

const {IdentityAwareProxyAdminV1Beta1Client} = require('@google-cloud/iap').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new IdentityAwareProxyAdminV1Beta1Client();

/**
 * Retrieves the IAM policy for the specified Identity-Aware Proxy resource.
 *
 * @param {string} resource - The Identity-Aware Proxy protected resource for which to retrieve the IAM policy, such as 'projects/{project_id}/iap_web'.
 */
async function getIamPolicy(resource) {
  try {
    const request = {
      resource,
    };

    const [policy] = await client.getIamPolicy(request);
    console.log(`Retrieved IAM policy for resource: ${resource}`);
    console.log(`Policy ETag: ${policy.etag}`);
    if (policy.bindings) {
      console.log(`Role bindings count: ${policy.bindings.length}`);
    }
    return policy;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource=${resource} not found: ${err.message}`);
      throw err;
    }
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing resource=${resource}: ${err.message}`);
      throw err;
    }
    console.error(`error: failed to retrieve IAM policy for resource=${resource}: ${err.message}`);
    throw err;
  }
}

module.exports = { getIamPolicy };
// [END iap_v1beta1_identityawareproxyadminv1beta1_iampolicy_get]