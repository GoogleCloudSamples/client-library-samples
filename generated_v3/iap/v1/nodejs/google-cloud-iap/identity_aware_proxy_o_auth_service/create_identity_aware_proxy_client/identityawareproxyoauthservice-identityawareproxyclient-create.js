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

// [START iap_v1_identityawareproxyoauthservice_identityawareproxyclient_create]

const {IdentityAwareProxyOAuthServiceClient} = require('@google-cloud/iap');
const {status} = require('@grpc/grpc-js');

const client = new IdentityAwareProxyOAuthServiceClient();

/**
 * Use the createIdentityAwareProxyClient method
 *
 * @param {string} brandId - Server-generated identifier of the OAuth brand.
 * @param {string} projectId - Google Cloud Project ID or project number.
 */
async function createIdentityAwareProxyClient(brandId, projectId) {
  try {
    const parent = `projects/${projectId}/brands/${brandId}`;
    const identityAwareProxyClient = {
      displayName: 'Sample IAP Client',
    };

    const [response] = await client.createIdentityAwareProxyClient({
      parent,
      identityAwareProxyClient,
    });

    console.log(`Created Identity-Aware Proxy client: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent brand exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the client does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateIdentityAwareProxyClient failed for brand ${brandId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END iap_v1_identityawareproxyoauthservice_identityawareproxyclient_create]

module.exports = { createIdentityAwareProxyClient };