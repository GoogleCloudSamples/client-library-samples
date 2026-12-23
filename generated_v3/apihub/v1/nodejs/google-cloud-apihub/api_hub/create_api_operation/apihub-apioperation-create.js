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

// [START apihub_v1_apihub_apioperation_create]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Creates an API operation in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} apiId - ID of the parent API (for example, 'example-api-id'). Sourced from an existing Api resource.
 * @param {string} versionId - ID of the parent Version (for example, 'example-version-id'). Sourced from an existing Version resource.
 * @param {string} apiOperationId - The ID to use for the API operation resource. If omitted, a system-generated ID is used. Must be 4-500 characters containing alphanumeric characters, hyphens, and underscores.
 */
async function createApiOperation(projectId, locationId, apiId, versionId, apiOperationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`;

    const httpOperation = {
      path: {
        path: '/pets',
      },
      method: 'GET',
    };

    const apiOperation = {
      details: {
        httpOperation,
        description: 'Retrieves pet resources',
      },
    };

    const request = {
      parent,
      apiOperationId,
      apiOperation,
    };

    const [response] = await client.createApiOperation(request);
    console.log(`Created API operation: ${response.name}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}, apiOperationId=${apiOperationId}`;
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: API operation already exists (${context}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Parent resource not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else {
      console.error(`error: API operation creation failed (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createApiOperation };
// [END apihub_v1_apihub_apioperation_create]