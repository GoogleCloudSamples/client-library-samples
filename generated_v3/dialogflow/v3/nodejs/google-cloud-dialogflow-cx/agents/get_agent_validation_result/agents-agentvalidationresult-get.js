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

// [START dialogflow_v3_agents_agentvalidationresult_get]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new AgentsClient();

/**
 * Use the getAgentValidationResult method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated UUID of the Dialogflow CX agent.
 */
async function getAgentValidationResult(projectId, locationId, agentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/validationResult`;

    // Regional endpoints require setting the apiEndpoint client option.
    const agentsClient =
      locationId === 'global'
        ? client
        : new AgentsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          });

    const request = {
      name,
    };

    const [response] = await agentsClient.getAgentValidationResult(request);

    console.log(`Agent validation result: ${response.name}`);
    if (response.flowValidationResults && response.flowValidationResults.length > 0) {
      console.log(`Flow validation results count: ${response.flowValidationResults.length}`);
    } else {
      console.log('No flow validation issues found.');
    }

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Agent validation result not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Failed to retrieve agent validation result: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAgentValidationResult };
// [END dialogflow_v3_agents_agentvalidationresult_get]