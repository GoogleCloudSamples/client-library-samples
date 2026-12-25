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

// [START securesourcemanager_v1_securesourcemanager_repository_update]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Use the updateRepository method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region of the repository.
 * @param {string} repositoryId - The caller-chosen ID of the repository to update.
 */
async function updateRepository(projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });
  try {
    const repository = {
      name: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`,
      description: 'Updated repository description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateRepository({
      repository,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Repository updated: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Repository not found (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to update repository (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, code=${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateRepository };
// [END securesourcemanager_v1_securesourcemanager_repository_update]