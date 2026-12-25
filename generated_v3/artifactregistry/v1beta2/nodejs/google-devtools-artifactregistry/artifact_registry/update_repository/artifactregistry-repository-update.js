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

'use strict';

// [START artifactregistry_v1beta2_artifactregistry_repository_update]

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Updates the description of an Artifact Registry repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region of the repository.
 * @param {string} repositoryId - The Artifact Registry repository ID.
 */
async function updateRepository(projectId, locationId, repositoryId) {
  try {
    const repository = {
      name: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`,
      description: 'Updated repository description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateRepository({
      repository,
      updateMask,
    });

    console.log(`Updated repository: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateRepository failed for repository ${repositoryId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END artifactregistry_v1beta2_artifactregistry_repository_update]

module.exports = { updateRepository };