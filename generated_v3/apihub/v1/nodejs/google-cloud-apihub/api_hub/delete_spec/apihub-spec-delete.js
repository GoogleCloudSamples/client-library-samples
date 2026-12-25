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

// [START apihub_v1_apihub_spec_delete]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Deletes a specification from an API version in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the API Hub resources are hosted (for example, 'global').
 * @param {string} apiId - The ID of the parent API resource.
 * @param {string} versionId - The ID of the parent API version containing the spec.
 * @param {string} specId - The ID of the spec to delete.
 */
async function deleteSpec(projectId, locationId, apiId, versionId, specId) {
  const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/specs/${specId}`;

  try {
    // Deleting a spec also deletes any operations parsed from it.
    await client.deleteSpec({name});
    console.log(`Deleted spec: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Spec not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied deleting spec: ${name}`);
    } else {
      console.error(`API error deleting spec: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSpec };
// [END apihub_v1_apihub_spec_delete]