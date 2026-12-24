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

// [START apihub_v1_apihubdependencies_dependency_delete]
'use strict';

const {ApiHubDependenciesClient} = require('@google-cloud/apihub');

const client = new ApiHubDependenciesClient();

/**
 * Deletes a dependency resource in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} dependencyId - The ID of the dependency to delete.
 */
async function deleteDependency(projectId, locationId, dependencyId) {
  const name = `projects/${projectId}/locations/${locationId}/dependencies/${dependencyId}`;
  const request = {
    name,
  };

  try {
    await client.deleteDependency(request);
    console.log(`Deleted dependency: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete dependency (project=${projectId}, location=${locationId}, dependency=${dependencyId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteDependency };
// [END apihub_v1_apihubdependencies_dependency_delete]