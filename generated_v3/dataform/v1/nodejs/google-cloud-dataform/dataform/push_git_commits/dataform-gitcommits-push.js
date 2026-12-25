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

// [START dataform_v1_dataform_push_git_commits]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Pushes Git commits from a Dataform workspace to the remote repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dataform location or region.
 * @param {string} repositoryId - The Dataform repository ID.
 * @param {string} workspaceId - The Dataform workspace ID.
 */
async function pushGitCommits(projectId, locationId, repositoryId, workspaceId) {
  try {
    const name = client.workspacePath(
      projectId,
      locationId,
      repositoryId,
      workspaceId
    );

    await client.pushGitCommits({name});

    console.log(`Pushed commits from workspace: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: PushGitCommits request failed for workspace ${workspaceId} in repository ${repositoryId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_push_git_commits]

module.exports = { pushGitCommits };