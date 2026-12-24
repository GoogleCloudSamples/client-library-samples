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

// [START dataform_v1beta1_dataform_workflowinvocation_get]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Retrieves a Dataform workflow invocation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dataform repository is located.
 * @param {string} repositoryId - The ID of the Dataform repository. This is caller-specified during repository creation.
 * @param {string} workflowInvocationId - The server-generated ID of the workflow invocation to retrieve, obtained from a previous workflow invocation creation or listing.
 */
async function getWorkflowInvocation(projectId, locationId, repositoryId, workflowInvocationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workflowInvocations/${workflowInvocationId}`;

    const request = {
      name,
    };

    const [workflowInvocation] = await client.getWorkflowInvocation(request);

    console.log(`Retrieved workflow invocation: ${workflowInvocation.name}`);
    console.log(`State: ${workflowInvocation.state}`);
    return workflowInvocation;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetWorkflowInvocation request failed for invocation ${workflowInvocationId} in repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1beta1_dataform_workflowinvocation_get]

module.exports = { getWorkflowInvocation };