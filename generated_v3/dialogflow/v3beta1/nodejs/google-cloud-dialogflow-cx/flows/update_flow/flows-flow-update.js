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

// [START dialogflow_v3beta1_flows_flow_update]

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates a Dialogflow CX flow's description.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} flowId - The server-generated ID of the Dialogflow CX flow to update.
 */
async function updateFlow(projectId, locationId, agentId, flowId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new FlowsClient(clientOptions);

    const flow = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`,
      description: 'Updated flow description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateFlow({
      flow,
      updateMask,
    });

    console.log(`Flow updated: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the flow parameters and field mask are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateFlow request failed for flow ${flowId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_flows_flow_update]

module.exports = { updateFlow };