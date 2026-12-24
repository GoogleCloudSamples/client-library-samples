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

// [START dialogflow_v3_agents_validate_agent]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Validate a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated unique identifier of the Dialogflow CX agent (for example, a UUID string).
 */
async function validateAgent(projectId, locationId, agentId) {
  let client;
  if (locationId === 'global') {
    client = new AgentsClient();
  } else {
    client = new AgentsClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });
  }

  try {
    // Construct the resource name for the agent
    // Agents in draft version should be trained prior to validation
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      name,
    };

    const [response] = await client.validateAgent(request);

    const flowCount = response.flowValidationResults
      ? response.flowValidationResults.length
      : 0;
    console.log(`Agent validation completed: ${response.name}`);
    console.log(`Flow Validation Results: ${flowCount}`);
    return response;
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, agentId=${agentId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Agent not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${context}): ${err.message}`);
    } else {
      console.error(`error: Validation failed (${context}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { validateAgent };
// [END dialogflow_v3_agents_validate_agent]