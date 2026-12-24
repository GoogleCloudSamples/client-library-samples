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

// [START dataform_v1beta1_dataform_remove_directory]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');

const client = new DataformClient();

/**
 * Removes a directory and all of its contents from a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1') hosting the Dataform repository.
 * @param {string} repositoryId - The caller-chosen identifier of the Dataform repository.
 * @param {string} workspaceId - The caller-chosen identifier of the Dataform workspace.
 * @param {string} path - The full path of the directory to remove, relative to the workspace root (for example, 'definitions/models').
 */
async function removeDirectory(projectId, locationId, repositoryId, workspaceId, path) {
  try {
    const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;

    await client.removeDirectory({
      workspace,
      path,
    });

    console.log(`Directory removed: ${path}`);
  } catch (err) {
    console.error(
      `error: failed to remove directory (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}, path=${path}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { removeDirectory };
// [END dataform_v1beta1_dataform_remove_directory]