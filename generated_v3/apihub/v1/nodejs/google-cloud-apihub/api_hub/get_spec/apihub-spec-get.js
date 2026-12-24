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

// [START apihub_v1_apihub_spec_get]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Retrieves an API specification from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the API Hub instance is hosted (for example, 'us-central1' or 'global').
 * @param {string} apiId - The ID of the API resource (caller-chosen or server-generated during creation, for example 'example-api-id').
 * @param {string} versionId - The ID of the API version (caller-chosen or server-generated during creation, for example 'example-version-id').
 * @param {string} specId - The ID of the spec resource (caller-chosen or server-generated during creation, for example 'example-spec-id').
 */
async function getSpec(projectId, locationId, apiId, versionId, specId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/specs/${specId}`;

    const [response] = await client.getSpec({name});

    const createTime = response.createTime?.seconds
      ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
      : 'N/A';

    console.log(`Spec Name: ${response.name}`);
    console.log(`Create Time: ${createTime}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Source URI: ${response.sourceUri || 'N/A'}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Spec not found (project=${projectId}, location=${locationId}, api=${apiId}, version=${versionId}, spec=${specId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied accessing spec (project=${projectId}, location=${locationId}, api=${apiId}, version=${versionId}, spec=${specId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve spec (project=${projectId}, location=${locationId}, api=${apiId}, version=${versionId}, spec=${specId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getSpec };
// [END apihub_v1_apihub_spec_get]