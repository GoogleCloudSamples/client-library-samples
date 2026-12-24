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

// [START apihub_v1_apihub_externalapi_delete]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Deletes an External API from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} externalApiId - The ID of the External API to delete (4-500 alphanumeric, hyphen, or underscore characters).
 */
async function deleteExternalApi(projectId, locationId, externalApiId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/externalApis/${externalApiId}`;
    const request = {
      name,
    };

    await client.deleteExternalApi(request);
    console.log(`Deleted external API: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: External API not found (projectId=${projectId}, locationId=${locationId}, externalApiId=${externalApiId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied deleting external API (projectId=${projectId}, locationId=${locationId}, externalApiId=${externalApiId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to delete external API (projectId=${projectId}, locationId=${locationId}, externalApiId=${externalApiId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteExternalApi };
// [END apihub_v1_apihub_externalapi_delete]