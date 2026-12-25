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

// [START apihub_v1_apihub_version_create]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Creates a version within an existing API in the API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} apiId - ID of the API (for example, 'example-api-id')
 * @param {string} versionId - Optional ID to use for the API version (for example, 'v1-0-0').
 */
async function createVersion(projectId, locationId, apiId, versionId) {
  try {
    const version = {
      displayName: 'v1.0.0',
      description: 'Production release of the API version',
    };
    const parent = `projects/${projectId}/locations/${locationId}/apis/${apiId}`;

    const request = {
      parent,
      ...(versionId ? {versionId} : {}),
      version,
    };

    const [response] = await client.createVersion(request);
    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    console.log(`Description: ${response.description || ''}`);
  } catch (err) {
    const context = `projectId=${projectId} locationId=${locationId} apiId=${apiId} versionId=${versionId}`;
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Version already exists (${context}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to create version (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createVersion };
// [END apihub_v1_apihub_version_create]