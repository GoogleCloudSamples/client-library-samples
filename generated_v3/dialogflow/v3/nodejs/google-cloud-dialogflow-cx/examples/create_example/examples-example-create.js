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

// [START dialogflow_v3_examples_example_create]

const {ExamplesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates an example for a Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent, retrieved from an existing agent.
 * @param {string} playbookId - The server-generated ID of the playbook, retrieved from an existing playbook.
 */
async function createExample(projectId, locationId, agentId, playbookId) {
  try {
    const apiEndpoint =
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`;
    const client = new ExamplesClient({apiEndpoint});

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}`;

    const userAction = {
      userUtterance: {
        text: 'Hello',
      },
    };

    const agentAction = {
      agentUtterance: {
        text: 'Hello, how can I help you today?',
      },
    };

    const example = {
      displayName: 'example-playbook-example',
      conversationState: 'OUTPUT_STATE_OK',
      actions: [userAction, agentAction],
    };

    const [response] = await client.createExample({
      parent,
      example,
    });

    console.log(`Created example: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify the resource does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateExample request failed for playbook ${playbookId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_examples_example_create]

module.exports = {createExample};