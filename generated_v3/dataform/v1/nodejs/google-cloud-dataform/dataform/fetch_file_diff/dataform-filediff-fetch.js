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

// [START dataform_v1_dataform_fetch_file_diff]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Fetches the diff of uncommitted changes for a specific file within a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dataform repository resides (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 * @param {string} path - The file path relative to the workspace root.
 */
async function fetchFileDiff(projectId, locationId, repositoryId, workspaceId, path) {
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
    };

    const [response] = await client.fetchFileDiff(request);

    console.log(`Fetched file diff for: ${path}`);
    console.log(`Formatted diff:\n${response.formattedDiff}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, workspaceId=${workspaceId}, path=${path}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (${context}): ${err.message}`);
    } else {
      console.error(`error: RPC error (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { fetchFileDiff };
// [END dataform_v1_dataform_fetch_file_diff]