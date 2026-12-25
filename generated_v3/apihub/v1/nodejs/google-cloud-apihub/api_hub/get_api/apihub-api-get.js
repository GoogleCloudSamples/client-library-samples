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

// [START apihub_v1_apihub_api_get]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Retrieves an API resource from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the API Hub instance is located (for example, 'us-central1').
 * @param {string} apiId - The ID of the API resource to retrieve.
 */
async function getApi(projectId, locationId, apiId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}`;
    const [response] = await client.getApi({name});

    console.log(`API resource name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: API resource not found (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while retrieving API (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve API (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getApi };
// [END apihub_v1_apihub_api_get]