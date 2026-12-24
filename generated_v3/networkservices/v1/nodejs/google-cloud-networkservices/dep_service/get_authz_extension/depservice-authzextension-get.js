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

// [START networkservices_v1_depservice_authzextension_get]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Use the getAuthzExtension method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or a supported region).
 * @param {string} authzExtensionId - The identifier of the AuthzExtension resource.
 */
async function getAuthzExtension(projectId, locationId, authzExtensionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/authzExtensions/${authzExtensionId}`;

    const [authzExtension] = await client.getAuthzExtension({name});

    console.log(`Retrieved AuthzExtension: ${authzExtension.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: getAuthzExtension request failed for authzExtension ${authzExtensionId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_depservice_authzextension_get]

module.exports = { getAuthzExtension };