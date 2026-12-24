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

// [START dataform_v1_dataform_move_directory]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the moveDirectory method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the Dataform repository and workspace.
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 * @param {string} path - The directory's full path including directory name, relative to the workspace root.
 * @param {string} newPath - The new path for the directory including directory name, rooted at workspace root.
 */
async function moveDirectory(projectId, locationId, repositoryId, workspaceId, path, newPath) {
  try {
    const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;

    await client.moveDirectory({
      workspace,
      path,
      newPath,
    });

    console.log(`Moved directory from ${path} to ${newPath}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}, path=${path}, newPath=${newPath}): ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Target directory path already exists (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}, path=${path}, newPath=${newPath}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}, path=${path}, newPath=${newPath}): ${err.message}`);
    } else {
      console.error(`error: Failed to move directory (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}, path=${path}, newPath=${newPath}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { moveDirectory };
// [END dataform_v1_dataform_move_directory]