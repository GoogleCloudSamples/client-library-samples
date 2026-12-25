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

// [START dataform_v1beta1_dataform_workflowinvocations_list]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Lists workflow invocations in a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Dataform repository.
 * @param {string} repositoryId - The ID of the Dataform repository.
 */
async function listWorkflowInvocations(projectId, locationId, repositoryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const [invocations] = await client.listWorkflowInvocations({
      parent,
    });

    if (!invocations || invocations.length === 0) {
      console.log('No workflow invocations found.');
      return;
    }

    for (const invocation of invocations) {
      console.log(`Workflow invocation: ${invocation.name}`);
      console.log(`State: ${invocation.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the repository exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListWorkflowInvocations request failed for repository ${repositoryId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1beta1_dataform_workflowinvocations_list]

module.exports = { listWorkflowInvocations };