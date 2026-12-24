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

// [START dataform_v1beta1_dataform_read_repository_file]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Reads the contents of a file from an unlinked Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project').
 * @param {string} locationId - The Google Cloud region where the repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The caller-chosen ID of the Dataform repository (for example, 'example-repository').
 * @param {string} path - Full file path to read from the repository root including filename (for example, 'workflow_settings.yaml').
 */
async function readRepositoryFile(projectId, locationId, repositoryId, path) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const request = {
      name,
      path,
    };

    const [response] = await client.readRepositoryFile(request);
    const content = Buffer.from(response.contents).toString('utf8');

    console.log(`Read file successfully: ${path}`);
    console.log(`File content:\n${content}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository or file not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, path=${path}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing repository (project=${projectId}, location=${locationId}, repository=${repositoryId}, path=${path}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error (status code ${err.code}, project=${projectId}, location=${locationId}, repository=${repositoryId}, path=${path}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (project=${projectId}, location=${locationId}, repository=${repositoryId}, path=${path}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { readRepositoryFile };
// [END dataform_v1beta1_dataform_read_repository_file]