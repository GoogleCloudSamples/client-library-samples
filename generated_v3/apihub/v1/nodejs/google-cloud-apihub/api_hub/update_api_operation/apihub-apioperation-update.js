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

// [START apihub_v1_apihub_apioperation_update]

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Use the updateApiOperation method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located.
 * @param {string} apiId - The ID of the API.
 * @param {string} versionId - The ID of the API version.
 * @param {string} operationId - The ID of the API operation.
 */
async function updateApiOperation(projectId, locationId, apiId, versionId, operationId) {
  try {
    const updateMask = {
      paths: ['details.description'],
    };

    const apiOperation = {
      name: `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/operations/${operationId}`,
      details: {
        description: 'Updated description for the API operation.',
      },
    };

    const request = {
      apiOperation,
      updateMask,
    };

    const [response] = await client.updateApiOperation(request);
    console.log(`Updated API operation: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateApiOperation request failed for operation ${operationId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END apihub_v1_apihub_apioperation_update]

module.exports = { updateApiOperation };