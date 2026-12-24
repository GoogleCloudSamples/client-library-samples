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

// [START dialogflow_v3_flows_validate_flow]

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Validates the specified flow and logs validation issues.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique ID of the Dialogflow CX agent.
 * @param {string} flowId - The ID of the flow to validate.
 */
async function validateFlow(projectId, locationId, agentId, flowId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new FlowsClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    const request = {
      name,
    };

    const [response] = await client.validateFlow(request);
    console.log(`Validation result name: ${response.name}`);
    if (response.validationMessages && response.validationMessages.length > 0) {
      console.log(
        `Validation messages count: ${response.validationMessages.length}`
      );
    } else {
      console.log('No validation issues found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the account has permissions to validate the flow: ${err.message}`
      );
    } else {
      console.error(
        `Error: ValidateFlow request failed for flow ${flowId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_flows_validate_flow]

module.exports = { validateFlow };