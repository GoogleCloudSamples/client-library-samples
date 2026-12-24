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

// [START artifactregistry_v1beta2_artifactregistry_tag_create]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry').v1beta2;
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Use the createTag method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The regional or multi-regional location of the repository.
 * @param {string} repositoryId - The ID of the repository containing the package.
 * @param {string} packageId - The ID of the package within the repository.
 * @param {string} tagId - The caller-chosen ID of the tag to create.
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
    console.log(`Target version: ${response.version}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Tag ${tagId} already exists:`, err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error('Package or version resource not found:', err.message);
    } else {
      console.error('Failed to create tag:', err.message);
    }
    throw err;
  }
}

module.exports = { createTag };
// [END artifactregistry_v1beta2_artifactregistry_tag_create]