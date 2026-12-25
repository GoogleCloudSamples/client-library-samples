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

// [START dialogflow_v3_flows_flow_create]
'use strict';

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new FlowsClient();

/**
 * Creates a flow in the specified Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '00000000-0000-0000-0000-000000000000'). Read this ID from an existing agent.
 */
async function createFlow(projectId, locationId, agentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const flow = {
      displayName: 'example-flow',
      description: 'An example flow created for Dialogflow CX.',
    };

    // Regional endpoints require a regional API endpoint configuration.
    const flowsClient =
      locationId && locationId !== 'global'
        ? new FlowsClient({apiEndpoint: `${locationId}-dialogflow.googleapis.com`})
        : client;

    const request = {
      parent,
      flow,
    };

    const [response] = await flowsClient.createFlow(request);
    console.log(`Created flow: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Flow already exists (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Agent not found (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument provided (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to create flow (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createFlow };
// [END dialogflow_v3_flows_flow_create]