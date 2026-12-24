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

// [START dialogflow_v3beta1_agents_agentvalidationresult_get]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieve the validation result for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated UUID identifier of the Dialogflow CX agent. Obtain this value from an existing agent via ListAgents or CreateAgent.
 */
async function getAgentValidationResult(projectId, locationId, agentId) {
  const client =
    locationId === 'global'
      ? new AgentsClient()
      : new AgentsClient({apiEndpoint: `${locationId}-dialogflow.googleapis.com`});

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/validationResult`;

    const request = {
      name,
    };

    const [response] = await client.getAgentValidationResult(request);
    console.log(`Validation result: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: validation result not found (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`);
    } else {
      console.error(`error: getAgentValidationResult failed (project=${projectId}, location=${locationId}, agent=${agentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAgentValidationResult };
// [END dialogflow_v3beta1_agents_agentvalidationresult_get]