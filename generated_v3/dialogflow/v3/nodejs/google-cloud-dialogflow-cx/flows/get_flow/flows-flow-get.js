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

// [START dialogflow_v3_flows_flow_get]

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} flowId - The ID of the flow, such as '00000000-0000-0000-0000-000000000000' for the default start flow or a server-generated UUID.
 */
async function getFlow(projectId, locationId, agentId, flowId) {
  try {
    const client = new FlowsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    const [flow] = await client.getFlow({name});

    console.log(`Flow name: ${flow.name}`);
    console.log(`Display name: ${flow.displayName}`);
    return flow;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetFlow request failed for flow ${flowId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_flows_flow_get]

module.exports = {getFlow};