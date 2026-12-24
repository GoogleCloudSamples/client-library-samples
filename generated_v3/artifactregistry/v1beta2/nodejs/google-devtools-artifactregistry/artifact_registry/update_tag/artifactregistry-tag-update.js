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

// [START artifactregistry_v1beta2_artifactregistry_tag_update]

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Use the updateTag method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the Artifact Registry repository.
 * @param {string} repositoryId - The Artifact Registry repository ID.
 * @param {string} packageId - The package ID containing the tag and versions.
 * @param {string} tagId - The ID of the tag to update.
 * @param {string} versionId - The version ID to which the tag should point.
 */
async function updateTag(projectId, locationId, repositoryId, packageId, tagId, versionId) {
  try {
    const tag = {
      name: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}/tags/${tagId}`,
      version: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}/versions/${versionId}`,
    };
    const updateMask = {
      paths: ['version'],
    };

    const [response] = await client.updateTag({
      tag,
      updateMask,
    });

    console.log(`Updated tag: ${response.name}`);
    console.log(`Target version: ${response.version}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateTag request failed for tag ${tagId} in project ${projectId}, location ${locationId}, repository ${repositoryId}, package ${packageId}: ${err.message}`
      );
    }
  }
}

// [END artifactregistry_v1beta2_artifactregistry_tag_update]

module.exports = { updateTag };