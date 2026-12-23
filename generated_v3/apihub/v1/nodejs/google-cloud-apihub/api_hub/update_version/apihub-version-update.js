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

// [START apihub_v1_apihub_version_update]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

const client = new ApiHubClient();

/**
 * Updates the description of an API version in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the API Hub instance is hosted (for example, 'global' or 'us-central1').
 * @param {string} apiId - The ID of the parent API (for example, 'example-api-id'). Sourced from an existing Api resource.
 * @param {string} versionId - The ID of the API version (for example, 'example-version-id'). Sourced from an existing Version resource.
 */
async function updateVersion(projectId, locationId, apiId, versionId) {
  try {
    const updateMask = {
      paths: ['description'],
    };

    const version = {
      name: `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`,
      description: 'Updated API version description',
    };

    const request = {
      version,
      updateMask,
    };

    const [response] = await client.updateVersion(request);
    console.log(`Updated version: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    console.error(
      `error: updateVersion failed for project=${projectId} location=${locationId} api=${apiId} version=${versionId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { updateVersion };
// [END apihub_v1_apihub_version_update]