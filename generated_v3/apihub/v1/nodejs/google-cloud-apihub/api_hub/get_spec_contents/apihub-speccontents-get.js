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

// [START apihub_v1_apihub_speccontents_get]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Retrieve the contents of an API Hub spec.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where API Hub is provisioned (for example, 'us-central1').
 * @param {string} apiId - The ID of the API resource (for example, 'example-api-id').
 * @param {string} versionId - The ID of the API version (for example, 'example-version-id').
 * @param {string} specId - The ID of the API spec whose contents are to be retrieved (for example, 'example-spec-id').
 */
async function getSpecContents(projectId, locationId, apiId, versionId, specId) {
  const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/specs/${specId}`;

  try {
    const request = {
      name,
    };

    const [specContents] = await client.getSpecContents(request);

    console.log(`Content size in bytes: ${specContents.contents ? specContents.contents.length : 0}`);
    console.log(`MIME type: ${specContents.mimeType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Spec not found for project=${projectId} location=${locationId} api=${apiId} version=${versionId} spec=${specId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project=${projectId} location=${locationId} api=${apiId} version=${versionId} spec=${specId}: ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve spec contents for project=${projectId} location=${locationId} api=${apiId} version=${versionId} spec=${specId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSpecContents };
// [END apihub_v1_apihub_speccontents_get]