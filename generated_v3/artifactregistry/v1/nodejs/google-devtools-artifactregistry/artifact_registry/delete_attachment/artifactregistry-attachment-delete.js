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

// [START artifactregistry_v1_artifactregistry_attachment_delete]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');

const client = new ArtifactRegistryClient();

/**
 * Deletes an Artifact Registry attachment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the repository (for example, us-central1).
 * @param {string} repositoryId - The Artifact Registry repository ID.
 * @param {string} attachmentId - The ID of the attachment to delete.
 */
async function deleteAttachment(projectId, locationId, repositoryId, attachmentId) {
  try {
    const name = client.attachmentPath(
      projectId,
      locationId,
      repositoryId,
      attachmentId
    );

    // DeleteAttachment initiates a long-running operation.
    const [operation] = await client.deleteAttachment({name});
    await operation.promise();

    console.log(`Deleted attachment: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete attachment ${attachmentId} in repository ${repositoryId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteAttachment };
// [END artifactregistry_v1_artifactregistry_attachment_delete]