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

// [START dataform_v1beta1_dataform_move_directory]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Moves a directory and its contents to a new path in a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dataform region or location ID.
 * @param {string} repositoryId - The Dataform repository ID.
 * @param {string} workspaceId - The Dataform workspace ID.
 * @param {string} newPath - The new path for the directory including directory name, rooted at workspace root.
 * @param {string} path - The directory's full path including directory name, relative to the workspace root.
 */
async function moveDirectory(projectId, locationId, repositoryId, workspaceId, newPath, path) {
  const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;
  try {
    const request = {
      workspace,
      path,
      newPath,
    };

    await client.moveDirectory(request);
    console.log(`Successfully moved directory '${path}' to '${newPath}' in workspace: ${workspace}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found moving '${path}' to '${newPath}' in ${workspace}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: target path already exists moving '${path}' to '${newPath}' in ${workspace}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument moving '${path}' to '${newPath}' in ${workspace}: ${err.message}`);
    } else {
      console.error(`error: failed to move '${path}' to '${newPath}' in ${workspace}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { moveDirectory };
// [END dataform_v1beta1_dataform_move_directory]