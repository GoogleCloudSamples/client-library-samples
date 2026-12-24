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

// [START dataform_v1beta1_dataform_pull_git_commits]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');

const client = new DataformClient();

/**
 * Pulls Git commits into a Dataform workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dataform workspace is located.
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workspaceId - The ID of the Dataform workspace.
 */
async function pullGitCommits(projectId, locationId, repositoryId, workspaceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;
    const author = {
      name: 'Example Author',
      emailAddress: 'example-author@example.com',
    };

    const request = {
      name,
      author,
    };

    await client.pullGitCommits(request);
    console.log(`Pulled Git commits into workspace: ${name}`);
  } catch (err) {
    console.error(
      `error: pullGitCommits failed for projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}, workspaceId=${workspaceId}, code=${err.code || 'UNKNOWN'}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { pullGitCommits };
// [END dataform_v1beta1_dataform_pull_git_commits]