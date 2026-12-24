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

// [START apihub_v1_apihub_spec_update]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

const client = new ApiHubClient();

/**
 * Updates the display name of an API Hub spec.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the API Hub resources are hosted (for example, 'us-central1').
 * @param {string} apiId - The ID of the parent API resource.
 * @param {string} versionId - The ID of the parent API version resource.
 * @param {string} specId - The ID of the spec to update.
 */
async function updateSpec(projectId, locationId, apiId, versionId, specId) {
  try {
    const spec = {
      name: `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/specs/${specId}`,
      displayName: 'Updated Spec Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      spec,
      updateMask,
    };

    const [response] = await client.updateSpec(request);

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.updateTime && response.updateTime.seconds) {
      console.log(`Update Time: ${new Date(Number(response.updateTime.seconds) * 1000).toISOString()}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to update spec (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}, specId=${specId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateSpec };
// [END apihub_v1_apihub_spec_update]