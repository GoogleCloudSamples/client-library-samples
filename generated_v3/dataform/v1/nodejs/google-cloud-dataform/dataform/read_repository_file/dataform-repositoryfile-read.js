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

// [START dataform_v1_dataform_read_repository_file]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Reads a file from a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Dataform repository (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} path - The full file path including filename, relative to the repository root (for example, 'workflow_settings.yaml').
 */
async function readRepositoryFile(projectId, locationId, repositoryId, path) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const request = {
      name,
      path,
    };

    const [response] = await client.readRepositoryFile(request);

    console.log(`Successfully read repository file: ${path}`);
    if (response.contents) {
      console.log(`File content:\n${Buffer.from(response.contents).toString('utf8')}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: repository or file not found (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, path=${path}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied accessing repository (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, path=${path}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to read repository file (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, path=${path}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { readRepositoryFile };
// [END dataform_v1_dataform_read_repository_file]