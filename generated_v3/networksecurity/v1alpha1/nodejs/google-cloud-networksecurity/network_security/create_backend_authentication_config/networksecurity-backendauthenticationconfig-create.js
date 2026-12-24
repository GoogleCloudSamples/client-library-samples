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

// [START networksecurity_v1alpha1_networksecurity_backendauthenticationconfig_create]

const {NetworkSecurityClient} = require('@google-cloud/network-security').v1alpha1;
const {status} = require('@grpc/grpc-js');

const client = new NetworkSecurityClient();

/**
 * Use the createBackendAuthenticationConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the BackendAuthenticationConfig, such as 'global' or a supported region.
 * @param {string} backendAuthenticationConfigId - User-specified ID for the backend authentication config to create. Must be 1 to 63 characters long, containing only letters, numbers, hyphens, and underscores, and cannot start with a number.
 */
async function createBackendAuthenticationConfig(projectId, locationId, backendAuthenticationConfigId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const backendAuthenticationConfig = {
      wellKnownRoots: 'PUBLIC_ROOTS',
      description: 'Backend authentication configuration trusting public root CAs',
    };

    const request = {
      parent,
      backendAuthenticationConfigId,
      backendAuthenticationConfig,
    };

    const [operation] = await client.createBackendAuthenticationConfig(request);
    const [response] = await operation.promise();

    console.log(`Created BackendAuthenticationConfig: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify that the resource ID is unique and select an unused identifier: ${err.message}`);
    } else {
      console.error(
        `Error: CreateBackendAuthenticationConfig request failed for config ${backendAuthenticationConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1alpha1_networksecurity_backendauthenticationconfig_create]

module.exports = { createBackendAuthenticationConfig };