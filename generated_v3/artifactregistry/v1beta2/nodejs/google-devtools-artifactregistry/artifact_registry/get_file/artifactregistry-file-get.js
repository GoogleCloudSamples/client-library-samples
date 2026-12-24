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

// [START artifactregistry_v1beta2_artifactregistry_file_get]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry').v1beta2;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a file from an Artifact Registry repository.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The regional or multi-regional location (for example, 'us-central1').
 * @param {string} repositoryId The Artifact Registry repository ID.
 * @param {string} fileId The file ID, with any slashes URL-escaped (for example, 'a%2Fb%2Fc.txt').
 */
async function getFile(projectId, locationId, repositoryId, fileId) {
  // Artifact Registry file operations require the regional or multi-regional endpoint.
  const apiEndpoint = locationId.includes('.')
    ? locationId
    : `${locationId}-artifactregistry.googleapis.com`;
  const client = new ArtifactRegistryClient({apiEndpoint});

  try {
    // Normalize fileId by extracting the file segment if a full name is passed
    // and ensuring any slashes are URL-encoded.
    const formattedFileId = fileId.startsWith('projects/')
      ? fileId.split('/files/')[1]
      : fileId.includes('/')
        ? fileId.replace(/\//g, '%2F')
        : fileId;

    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/files/${formattedFileId}`;

    const [file] = await client.getFile({name});

    console.log(`File name: ${file.name}`);
    console.log(`Size: ${file.sizeBytes} bytes`);
    console.log(`Create time: ${file.createTime?.seconds}`);
    return file;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`File resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing file: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Failed to retrieve file: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getFile};
// [END artifactregistry_v1beta2_artifactregistry_file_get]