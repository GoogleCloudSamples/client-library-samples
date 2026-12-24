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

// [START artifactregistry_v1_artifactregistry_import_apt_artifacts]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Imports APT artifacts from Cloud Storage into an Artifact Registry repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Artifact Registry repository.
 * @param {string} repositoryId - The Artifact Registry repository ID.
 * @param {string} gcsUri - The Cloud Storage URI of the Debian package to import.
 */
async function importAptArtifacts(projectId, locationId, repositoryId, gcsUri) {
  try {
    const gcsSource = {
      uris: [gcsUri],
      useWildcards: false,
    };

    const parent = client.repositoryPath(projectId, locationId, repositoryId);
    const request = {
      parent,
      gcsSource,
    };

    // Initialize the long-running import operation and wait for completion.
    const [operation] = await client.importAptArtifacts(request);
    const [response] = await operation.promise();

    console.log('Import operation completed.');
    if (response.aptArtifacts && response.aptArtifacts.length > 0) {
      for (const artifact of response.aptArtifacts) {
        console.log(`Architecture: ${artifact.architecture}`);
        console.log(`Component: ${artifact.component}`);
        console.log(`Package Name: ${artifact.packageName}`);
        console.log(`Resource ID: ${artifact.name}`);
      }
    }

    if (response.errors && response.errors.length > 0) {
      for (const item of response.errors) {
        const uris = item.gcsSource?.uris?.join(', ') || gcsUri;
        console.error(`error: Package import error for ${uris}: ${item.error?.message}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository or resource not found (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, gcsUri=${gcsUri}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing repository or source (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, gcsUri=${gcsUri}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument specified for import request (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, gcsUri=${gcsUri}): ${err.message}`);
    } else {
      console.error(`error: Failed to import APT artifacts (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, gcsUri=${gcsUri}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { importAptArtifacts };
// [END artifactregistry_v1_artifactregistry_import_apt_artifacts]