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

// [START apihub_v1_apihub_externalapi_update]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Use the updateExternalApi method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the API Hub instance is located (for example, 'global' or 'us-central1').
 * @param {string} externalApiId - The ID of the external API to update. This is caller-specified or server-generated when created.
 */
async function updateExternalApi(projectId, locationId, externalApiId) {
  try {
    const updateMask = {
      paths: ['display_name'],
    };
    const externalApi = {
      name: `projects/${projectId}/locations/${locationId}/externalApis/${externalApiId}`,
      displayName: 'Updated External API',
    };

    const request = {
      externalApi,
      updateMask,
    };

    // Perform partial update on the designated external API resource
    const [response] = await client.updateExternalApi(request);

    console.log(`Updated external API: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`External API not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API Hub update operation failed: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateExternalApi };
// [END apihub_v1_apihub_externalapi_update]