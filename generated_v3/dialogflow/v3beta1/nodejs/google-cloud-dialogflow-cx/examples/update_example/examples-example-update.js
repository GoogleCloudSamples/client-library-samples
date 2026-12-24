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

// [START dialogflow_v3beta1_examples_example_update]

const {ExamplesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates an example in a Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the Dialogflow CX agent (for example, 'global' or 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} playbookId - The ID of the playbook.
 * @param {string} exampleId - The server-generated ID of the playbook example.
 */
async function updateExample(projectId, locationId, agentId, playbookId, exampleId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new ExamplesClient(clientOptions);

  try {
    const example = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}/examples/${exampleId}`,
      displayName: 'Example updated display name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      example,
      updateMask,
    };

    const [response] = await client.updateExample(request);
    console.log(`Updated example: ${response.name}`);
    console.log(`Updated display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateExample request failed for example ${exampleId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_examples_example_update]

module.exports = { updateExample };