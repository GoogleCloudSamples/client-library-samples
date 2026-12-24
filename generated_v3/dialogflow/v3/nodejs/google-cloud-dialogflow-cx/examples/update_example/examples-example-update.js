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

// [START dialogflow_v3_examples_example_update]
'use strict';

const {ExamplesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const clientOptions = {};

/**
 * Updates the display name of an existing Dialogflow CX playbook example.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The region or location ID where the agent resides, such as 'global' or 'us-central1'.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} playbookId - The unique identifier of the playbook containing the example.
 * @param {string} exampleId - The unique identifier of the example to update.
 */
async function updateExample(projectId, locationId, agentId, playbookId, exampleId) {
  const options =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : clientOptions;
  const client = new ExamplesClient(options);

  try {
    const example = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}/examples/${exampleId}`,
      displayName: 'Updated Example Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      example,
      updateMask,
    };

    // Perform partial update on the specified example resource
    const [response] = await client.updateExample(request);

    console.log(`Updated example name: ${response.name}`);
    console.log(`Updated display name: ${response.displayName}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}, exampleId=${exampleId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (${context}): ${err.message}`);
    } else {
      console.error(`error: API operation failed (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateExample };
// [END dialogflow_v3_examples_example_update]