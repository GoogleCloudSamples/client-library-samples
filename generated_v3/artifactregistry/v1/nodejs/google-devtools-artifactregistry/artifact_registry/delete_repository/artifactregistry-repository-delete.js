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

// [START artifactregistry_v1_artifactregistry_repository_delete]

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Use the deleteRepository method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the repository.
 * @param {string} repositoryId - The user-specified ID of the repository to delete.
 */
async function deleteRepository(projectId, locationId, repositoryId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

    const [operation] = await client.deleteRepository({name});
    await operation.promise();

    console.log(`Deleted repository: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the repository exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: deleteRepository request failed for repository ${repositoryId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END artifactregistry_v1_artifactregistry_repository_delete]

module.exports = { deleteRepository };