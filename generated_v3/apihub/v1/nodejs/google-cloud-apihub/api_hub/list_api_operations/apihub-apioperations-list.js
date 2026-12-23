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

// [START apihub_v1_apihub_apioperations_list]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Lists API operations for a specific API version in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} apiId - The ID of the API resource (for example, 'example-api-id').
 * @param {string} versionId - The ID of the API version (for example, 'example-version-id').
 */
async function listApiOperations(projectId, locationId, apiId, versionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`;
    const [operations] = await client.listApiOperations({
      parent,
    });

    for (const operation of operations) {
      console.log(`Operation Name: ${operation.name}`);
      if (operation.createTime) {
        console.log(`Create Time: ${operation.createTime.seconds}`);
      }
      if (operation.details && operation.details.httpOperation) {
        console.log(`HTTP Method: ${operation.details.httpOperation.method}`);
        if (operation.details.httpOperation.path) {
          console.log(`HTTP Path: ${operation.details.httpOperation.path.path}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}): ${err.message}`);
    } else {
      console.error(`error: failed to list API operations (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listApiOperations };
// [END apihub_v1_apihub_apioperations_list]