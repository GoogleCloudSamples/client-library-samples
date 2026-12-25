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

// [START dataform_v1beta1_dataform_fetch_repository_history]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the fetchRepositoryHistory method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} repositoryId - The ID of the Dataform repository.
 */
async function fetchRepositoryHistory(projectId, locationId, repositoryId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const [commits] = await client.fetchRepositoryHistory({name});

    console.log(`Retrieved ${commits.length} commit(s) for repository ${repositoryId}:`);
    for (const commit of commits) {
      console.log(`Commit SHA: ${commit.commitSha}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the repository exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: FetchRepositoryHistory request failed for repository ${repositoryId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1beta1_dataform_fetch_repository_history]

module.exports = { fetchRepositoryHistory };