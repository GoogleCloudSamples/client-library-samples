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

// [START dataform_v1beta1_dataform_workflowinvocation_delete]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the deleteWorkflowInvocation method
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the Dataform repository.
 * @param {string} locationId - The Google Cloud region where the Dataform repository resides.
 * @param {string} repositoryId - The caller-specified ID of the Dataform repository.
 * @param {string} workflowInvocationId - The server-generated ID of the workflow invocation to delete. Read this from an existing workflow invocation resource.
 */
async function deleteWorkflowInvocation(projectId, locationId, repositoryId, workflowInvocationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workflowInvocations/${workflowInvocationId}`;

    await client.deleteWorkflowInvocation({name});
    console.log(`Deleted workflow invocation: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteWorkflowInvocation request failed for workflow invocation ${workflowInvocationId} in repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END dataform_v1beta1_dataform_workflowinvocation_delete]

module.exports = { deleteWorkflowInvocation };