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

// [START artifactregistry_v1_artifactregistry_tag_create]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Creates a tag for a package version in Artifact Registry.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region for the repository (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Artifact Registry repository containing the package.
 * @param {string} packageId - The package ID for which the tag is being created.
 * @param {string} tagId - The caller-chosen tag ID to create (for example, 'prod' or 'v1.0'). Must only contain characters in [a-zA-Z0-9-._~:@].
 */
async function createTag(projectId, locationId, repositoryId, packageId, tagId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}`;
    const versionId = '1.0.0';
    const tag = {
      name: `${parent}/tags/${tagId}`,
      version: `${parent}/versions/${versionId}`,
    };

    const request = {
      parent,
      tagId,
      tag,
    };

    const [response] = await client.createTag(request);
    console.log(`Created tag: ${response.name}`);
    console.log(`Tagged version: ${response.version}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Tag ${tagId} already exists in projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Target package or version not found in projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create tag ${tagId} in projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createTag };
// [END artifactregistry_v1_artifactregistry_tag_create]