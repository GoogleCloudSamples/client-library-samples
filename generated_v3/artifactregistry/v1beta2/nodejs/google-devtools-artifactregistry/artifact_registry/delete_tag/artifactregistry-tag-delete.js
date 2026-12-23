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

// [START artifactregistry_v1beta2_artifactregistry_tag_delete]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Use the deleteTag method
 *
 * @param {string} projectId - The Google Cloud project ID where the repository is hosted.
 * @param {string} locationId - The regional or multi-regional location of the Artifact Registry repository, such as us-central1.
 * @param {string} repositoryId - The ID of the Artifact Registry repository.
 * @param {string} packageId - The package name or ID. If the package part contains slashes, they must be escaped.
 * @param {string} tagId - The caller-chosen identifier of the tag to delete.
 */
async function deleteTag(projectId, locationId, repositoryId, packageId, tagId) {
  const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/packages/${packageId}/tags/${tagId}`;

  try {
    const request = {
      name,
    };

    await client.deleteTag(request);
    console.log(`Deleted tag: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Tag not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied when attempting to delete tag: ${name}`);
    } else {
      console.error(`Error deleting tag: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteTag };
// [END artifactregistry_v1beta2_artifactregistry_tag_delete]