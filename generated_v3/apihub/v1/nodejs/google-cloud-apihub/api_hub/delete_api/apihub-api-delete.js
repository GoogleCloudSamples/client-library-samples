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

// [START apihub_v1_apihub_api_delete]

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Use the deleteApi method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the API hub is hosted.
 * @param {string} apiId - The identifier of the API to delete. This is caller-chosen or system-generated upon creation; retrieve it from an existing API resource or ApiHub.ListApis.
 */
async function deleteApi(projectId, locationId, apiId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}`;

    await client.deleteApi({
      name,
    });

    console.log(`Deleted API: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the API resource exists and that the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: deleteApi failed for API ${apiId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END apihub_v1_apihub_api_delete]

module.exports = { deleteApi };