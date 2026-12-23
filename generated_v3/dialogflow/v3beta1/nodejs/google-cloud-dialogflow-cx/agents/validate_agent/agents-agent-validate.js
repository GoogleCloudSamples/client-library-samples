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

// [START dialogflow_v3beta1_agents_validate_agent]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Validate a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the agent to validate (for example, 'example-agent-id').
 */
async function validateAgent(projectId, locationId, agentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? { apiEndpoint: `${locationId}-dialogflow.googleapis.com` }
      : {};
  const client = new AgentsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      name,
    };

    const [response] = await client.validateAgent(request);

    console.log(`Validation result for agent: ${response.name}`);
    if (response.flowValidationResults && response.flowValidationResults.length > 0) {
      console.log(`Flow validation issues detected: ${response.flowValidationResults.length}`);
    } else {
      console.log('No flow validation issues detected.');
    }

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Agent not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument supplied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else {
      console.error(`error: Agent validation failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { validateAgent };
// [END dialogflow_v3beta1_agents_validate_agent]