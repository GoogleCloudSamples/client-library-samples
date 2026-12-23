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

// [START artifactregistry_v1_artifactregistry_dockerimage_get]

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Use the getDockerImage method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region of the repository.
 * @param {string} repositoryId - The Artifact Registry repository ID.
 * @param {string} dockerImageId - The Docker image identifier (formatted as {image}@{digest}). Server-generated upon push; obtain from an existing DockerImage resource or list operation.
 */
async function getDockerImage(projectId, locationId, repositoryId, dockerImageId) {
  try {
    // Construct the resource name for the target Docker image.
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/dockerImages/${dockerImageId}`;

    const [dockerImage] = await client.getDockerImage({name});

    console.log(`Image name: ${dockerImage.name}`);
    console.log(`URI: ${dockerImage.uri}`);
    console.log(`Tags: ${dockerImage.tags ? dockerImage.tags.join(', ') : 'none'}`);
    console.log(`Media type: ${dockerImage.mediaType}`);
    console.log(`Size (bytes): ${dockerImage.imageSizeBytes}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Failed to get Docker image ${dockerImageId} from repository ${repositoryId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END artifactregistry_v1_artifactregistry_dockerimage_get]

module.exports = { getDockerImage };