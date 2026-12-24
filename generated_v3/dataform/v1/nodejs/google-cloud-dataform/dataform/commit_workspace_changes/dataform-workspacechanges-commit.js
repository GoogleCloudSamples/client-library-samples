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

// [START dataform_v1_dataform_commit_workspace_changes]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the commitWorkspaceChanges method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 */
async function commitWorkspaceChanges(projectId, locationId, repositoryId, workspaceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;
    const author = {
      name: 'Example User',
      emailAddress: 'example-user@example.com',
    };

    const request = {
      name,
      author,
      commitMessage: 'Commit workspace changes',
    };

    await client.commitWorkspaceChanges(request);
    console.log(`Committed workspace changes: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CommitWorkspaceChanges request failed for workspace ${workspaceId} in repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_commit_workspace_changes]

module.exports = { commitWorkspaceChanges };