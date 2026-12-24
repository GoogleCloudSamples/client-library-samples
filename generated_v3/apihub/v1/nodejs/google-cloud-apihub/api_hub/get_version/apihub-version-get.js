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

// [START apihub_v1_apihub_version_get]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

const client = new ApiHubClient();

/**
 * Retrieves details for an API version in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} apiId - The ID of the parent API resource in API Hub.
 * @param {string} versionId - The ID of the API version in API Hub.
 */
async function getVersion(projectId, locationId, apiId, versionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`;
    const request = {
      name,
    };

    const [version] = await client.getVersion(request);

    console.log(`Version name: ${version.name}`);
    console.log(`Display name: ${version.displayName}`);
    if (version.createTime && version.createTime.seconds) {
      const createDate = new Date(Number(version.createTime.seconds) * 1000).toISOString();
      console.log(`Creation date: ${createDate}`);
    }
    console.log(`Description: ${version.description || ''}`);
  } catch (err) {
    console.error(
      `error: failed to get version (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {getVersion};
// [END apihub_v1_apihub_version_get]
