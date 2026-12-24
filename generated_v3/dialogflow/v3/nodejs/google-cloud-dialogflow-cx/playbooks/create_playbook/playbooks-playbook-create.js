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

// [START dialogflow_v3_playbooks_playbook_create]
'use strict';

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Dialogflow CX playbook for an agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is hosted (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the parent Dialogflow CX Agent.
 */
async function createPlaybook(projectId, locationId, agentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new PlaybooksClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const steps = [
      {text: 'Greet the customer and ask for their order identifier.'},
      {text: 'Retrieve the order status and communicate it to the customer.'},
    ];
    const instruction = {steps};
    const playbook = {
      displayName: 'customer-support-playbook',
      goal: 'Handle customer order queries and support requests',
      instruction,
    };

    const request = {
      parent,
      playbook,
    };

    const [response] = await client.createPlaybook(request);

    const createTime = response.createTime
      ? new Date(Number(response.createTime.seconds || 0) * 1000).toISOString()
      : 'N/A';

    console.log(`Created playbook: ${response.name}`);
    console.log(`Create time: ${createTime}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Goal: ${response.goal}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Playbook already exists in project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Parent resource not found for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create playbook in project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createPlaybook };
// [END dialogflow_v3_playbooks_playbook_create]