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

// [START dataform_v1beta1_dataform_move_file]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Moves a file within a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 * @param {string} newPath - The file destination path including filename, relative to the workspace root.
 * @param {string} path - The file source path including filename, relative to the workspace root.
 */
async function moveFile(projectId, locationId, repositoryId, workspaceId, newPath, path) {
  try {
    const workspace = client.workspacePath(
      projectId,
      locationId,
      repositoryId,
      workspaceId
    );

    const request = {
      workspace,
      path,
      newPath,
    };

    await client.moveFile(request);
    console.log(`Successfully moved file from ${path} to ${newPath}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found in project=${projectId} location=${locationId} repository=${repositoryId} workspace=${workspaceId} path=${path}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: destination file already exists in project=${projectId} location=${locationId} repository=${repositoryId} workspace=${workspaceId} newPath=${newPath}: ${err.message}`);
    } else {
      console.error(`error: failed to move file in project=${projectId} location=${locationId} repository=${repositoryId} workspace=${workspaceId} path=${path} newPath=${newPath}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { moveFile };
// [END dataform_v1beta1_dataform_move_file]