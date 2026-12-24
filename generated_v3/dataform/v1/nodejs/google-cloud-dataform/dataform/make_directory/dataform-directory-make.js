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

// [START dataform_v1_dataform_make_directory]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Creates a directory within a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 */
async function makeDirectory(projectId, locationId, repositoryId, workspaceId) {
  const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;
  const path = 'definitions/staging';

  try {
    const request = {
      workspace,
      path,
    };

    const [response] = await client.makeDirectory(request);
    console.log(`Created directory at path: ${path}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify whether the target path already exists: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: makeDirectory request failed for path ${path} in workspace ${workspaceId}, repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_make_directory]

module.exports = { makeDirectory };