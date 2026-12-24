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

// [START artifactregistry_v1_artifactregistry_npmpackage_get]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Retrieves an npm package from an Artifact Registry repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The regional or multi-regional location of the Artifact Registry repository.
 * @param {string} repositoryId - The ID of the Artifact Registry NPM repository.
 * @param {string} npmPackageId - The NPM package ID in format package:version (for example, 'example-package:1.0.0').
 */
async function getNpmPackage(projectId, locationId, repositoryId, npmPackageId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/npmPackages/${npmPackageId}`;
    const request = {
      name,
    };

    const [response] = await client.getNpmPackage(request);

    console.log(`Resource Name: ${response.name}`);
    console.log(`Package Name: ${response.packageName}`);
    console.log(`Version: ${response.version}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Artifact Registry NPM package not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, npmPackage=${npmPackageId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing Artifact Registry NPM package (project=${projectId}, location=${locationId}, repository=${repositoryId}, npmPackage=${npmPackageId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve NPM package (project=${projectId}, location=${locationId}, repository=${repositoryId}, npmPackage=${npmPackageId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getNpmPackage };
// [END artifactregistry_v1_artifactregistry_npmpackage_get]