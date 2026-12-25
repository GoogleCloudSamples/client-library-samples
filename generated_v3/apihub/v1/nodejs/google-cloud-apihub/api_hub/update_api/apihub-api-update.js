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

// [START apihub_v1_apihub_api_update]

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Use the updateApi method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the API Hub instance is hosted.
 * @param {string} apiId - The ID of the API resource to update.
 */
async function updateApi(projectId, locationId, apiId) {
  try {
    const api = {
      name: `projects/${projectId}/locations/${locationId}/apis/${apiId}`,
      description: 'Updated description for the API.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateApi({
      api,
      updateMask,
    });

    console.log(`Updated API: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: updateApi request failed for API ${apiId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END apihub_v1_apihub_api_update]

module.exports = { updateApi };