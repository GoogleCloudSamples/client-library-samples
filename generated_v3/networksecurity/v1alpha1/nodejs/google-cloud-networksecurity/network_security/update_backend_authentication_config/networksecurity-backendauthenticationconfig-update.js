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

// [START networksecurity_v1alpha1_networksecurity_backendauthenticationconfig_update]

const {NetworkSecurityClient} = require('@google-cloud/network-security').v1alpha1;
const {status} = require('@grpc/grpc-js');

const client = new NetworkSecurityClient();

/**
 * Updates an existing backend authentication configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location.
 * @param {string} backendAuthenticationConfigId - The ID of the existing BackendAuthenticationConfig resource to update.
 */
async function updateBackendAuthenticationConfig(projectId, locationId, backendAuthenticationConfigId) {
  try {
    const backendAuthenticationConfig = {
      name: `projects/${projectId}/locations/${locationId}/backendAuthenticationConfigs/${backendAuthenticationConfigId}`,
      description: 'Updated backend authentication configuration',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateBackendAuthenticationConfig({
      backendAuthenticationConfig,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated backend authentication configuration: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the resource exists and the identifier is valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateBackendAuthenticationConfig failed for backend authentication config ${backendAuthenticationConfigId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1alpha1_networksecurity_backendauthenticationconfig_update]

module.exports = { updateBackendAuthenticationConfig };