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

// [START dataform_v1_dataform_remove_file]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the removeFile method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dataform repository is located.
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace containing the file.
 */
async function removeFile(projectId, locationId, repositoryId, workspaceId) {
  try {
    const path = 'definitions/example.sql';
    const workspace = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;

    const request = {
      workspace,
      path,
    };

    await client.removeFile(request);
    console.log(`Successfully removed ${path} from workspace ${workspaceId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the workspace and file exist and the identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: removeFile request failed for workspace ${workspaceId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END dataform_v1_dataform_remove_file]

module.exports = { removeFile };