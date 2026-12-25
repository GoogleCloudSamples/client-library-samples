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

// [START dataform_v1beta1_dataform_fetch_file_diff]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Fetch the diff for an uncommitted file in a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} repositoryId - The caller-chosen ID of the Dataform repository.
 * @param {string} workspaceId - The caller-chosen ID of the Dataform workspace.
 * @param {string} path - The file's full path including filename, relative to the workspace root.
 */
async function fetchFileDiff(projectId, locationId, repositoryId, workspaceId, path) {
  try {
    const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;

    const request = {
      workspace,
      path,
    };

    const [response] = await client.fetchFileDiff(request);
    console.log(`Fetched diff for file: ${path}`);
    console.log(response.formattedDiff);
  } catch (err) {
    const ctx = `project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}, path=${path}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Workspace or file not found (${ctx}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${ctx}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${ctx}): ${err.message}`);
    } else {
      console.error(`error: Encountered error fetching file diff (${ctx}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { fetchFileDiff };
// [END dataform_v1beta1_dataform_fetch_file_diff]