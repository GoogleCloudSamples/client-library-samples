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

// [START apihub_v1_apihubdependencies_dependency_update]
'use strict';

const {ApiHubDependenciesClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubDependenciesClient();

/**
 * Updates the description of an existing API Hub dependency.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} dependencyId - The ID of the dependency to update.
 */
async function updateDependency(projectId, locationId, dependencyId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const dependency = {
      name: `projects/${projectId}/locations/${locationId}/dependencies/${dependencyId}`,
      description: 'Updated dependency description',
    };

    const request = {
      dependency,
      updateMask,
    };

    const [response] = await client.updateDependency(request);
    console.log(`Updated dependency: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Dependency ${dependencyId} not found in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for dependency ${dependencyId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to update dependency ${dependencyId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDependency };
// [END apihub_v1_apihubdependencies_dependency_update]