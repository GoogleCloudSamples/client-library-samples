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

// [START apihub_v1_apihub_apioperation_delete]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Deletes an API operation from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the API Hub instance is located.
 * @param {string} apiId - The ID of the API resource containing the version and operation.
 * @param {string} versionId - The ID of the API version containing the operation.
 * @param {string} operationId - The ID of the API operation to delete.
 */
async function deleteApiOperation(projectId, locationId, apiId, versionId, operationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/operations/${operationId}`;
    await client.deleteApiOperation({name});
    console.log(`Deleted API operation: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: API operation not found (project=${projectId}, location=${locationId}, api=${apiId}, version=${versionId}, operation=${operationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, api=${apiId}, version=${versionId}, operation=${operationId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete API operation (project=${projectId}, location=${locationId}, api=${apiId}, version=${versionId}, operation=${operationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteApiOperation };
// [END apihub_v1_apihub_apioperation_delete]