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

// [START artifactregistry_v1_artifactregistry_attachment_get]

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Use the getAttachment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Artifact Registry repository location.
 * @param {string} repositoryId - The ID of the Artifact Registry repository. This identifier is caller-chosen upon repository creation.
 * @param {string} attachmentId - The ID of the attachment to retrieve. This identifier is caller-chosen upon creation or retrieved from existing attachments.
 */
async function getAttachment(projectId, locationId, repositoryId, attachmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/attachments/${attachmentId}`;

    const [attachment] = await client.getAttachment({name});

    console.log(`Attachment: ${attachment.name}`);
    console.log(`Target: ${attachment.target}`);
    console.log(`Type: ${attachment.type}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetAttachment request failed for attachment ${attachmentId} in repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END artifactregistry_v1_artifactregistry_attachment_get]

module.exports = { getAttachment };