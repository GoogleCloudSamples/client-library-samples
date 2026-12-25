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

// [START dialogflow_v3beta1_flows_flow_create]

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a flow in the specified Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function createFlow(projectId, locationId, agentId) {
  try {
    const clientOptions =
      locationId && locationId !== 'global'
        ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
        : {};
    const client = new FlowsClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const flow = {
      displayName: 'demo-flow',
      description: 'Demo flow created by sample code',
    };

    const request = {
      parent,
      flow,
    };

    const [response] = await client.createFlow(request);
    console.log(`Created flow: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique display name for the flow: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the agent exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateFlow request failed for agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_flows_flow_create]

module.exports = { createFlow };