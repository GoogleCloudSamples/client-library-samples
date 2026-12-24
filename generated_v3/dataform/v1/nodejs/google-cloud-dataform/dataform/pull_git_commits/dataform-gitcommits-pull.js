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

// [START dataform_v1_dataform_pull_git_commits]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Pulls Git commits from a remote repository into a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 */
async function pullGitCommits(projectId, locationId, repositoryId, workspaceId) {
  try {
    const author = {
      name: 'Sample User',
      emailAddress: 'user@example.com',
    };
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;

    const request = {
      name,
      author,
    };

    await client.pullGitCommits(request);
    console.log(`Successfully pulled Git commits into workspace: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: workspace not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: git pull precondition failed (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}): ${err.message}`);
    } else {
      console.error(`error: failed to pull Git commits (project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { pullGitCommits };
// [END dataform_v1_dataform_pull_git_commits]