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

// [START apihub_v1_apihub_version_delete]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Use the deleteVersion method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} apiId - ID of the parent API resource (caller-chosen or server-generated, for example, 'example-api-id').
 * @param {string} versionId - ID of the Version to delete (caller-chosen or server-generated, for example, 'example-version-id'). Version aliases such as 'latest' are not permitted.
 */
async function deleteVersion(projectId, locationId, apiId, versionId) {
  const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`;

  try {
    const request = {
      name,
    };

    // Deletes the specified version from the API resource.
    await client.deleteVersion(request);
    console.log(`Deleted version: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Version not found: ${name}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Cannot delete version with dependent child resources: ${name}`);
    } else {
      console.error(`Failed to delete version: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteVersion };
// [END apihub_v1_apihub_version_delete]