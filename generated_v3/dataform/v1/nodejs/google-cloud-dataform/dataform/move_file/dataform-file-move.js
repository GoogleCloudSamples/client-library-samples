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

// [START dataform_v1_dataform_move_file]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the moveFile method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the repository and workspace reside.
 * @param {string} repositoryId - The Dataform repository ID containing the workspace.
 * @param {string} workspaceId - The Dataform workspace ID containing the file to move.
 */
async function moveFile(projectId, locationId, repositoryId, workspaceId) {
  try {
    const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;
    const path = 'definitions/example-file.sqlx';
    const newPath = 'definitions/example-file-renamed.sqlx';

    const request = {
      workspace,
      path,
      newPath,
    };

    await client.moveFile(request);
    console.log(`Moved file from ${path} to ${newPath} in workspace ${workspaceId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the workspace and source file exist and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the destination path does not conflict with an existing file: ${err.message}`
      );
    } else {
      console.error(
        `Error: moveFile request failed for workspace ${workspaceId} in repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_move_file]

module.exports = { moveFile };