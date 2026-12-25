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

// [START networkservices_v1_depservice_authzextension_update]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Updates an AuthzExtension resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location/region for the AuthzExtension, or 'global'.
 * @param {string} authzExtensionId - The identifier of the AuthzExtension resource to update.
 */
async function updateAuthzExtension(projectId, locationId, authzExtensionId) {
  try {
    const authzExtension = {
      name: `projects/${projectId}/locations/${locationId}/authzExtensions/${authzExtensionId}`,
      description: 'Updated description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateAuthzExtension({
      authzExtension,
      updateMask,
    });

    const [response] = await operation.promise();
    console.log(`Updated AuthzExtension: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateAuthzExtension request failed for authzExtension ${authzExtensionId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END networkservices_v1_depservice_authzextension_update]

module.exports = { updateAuthzExtension };