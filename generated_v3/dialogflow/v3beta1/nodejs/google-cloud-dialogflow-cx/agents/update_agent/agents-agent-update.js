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

// [START dialogflow_v3beta1_agents_agent_update]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Updates the description of a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent to update.
 */
async function updateAgent(projectId, locationId, agentId) {
  const clientOptions =
    locationId === 'global'
      ? {}
      : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`};
  const client = new AgentsClient(clientOptions);

  try {
    const agent = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}`,
      description: 'Updated Dialogflow CX Agent description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      agent,
      updateMask,
    };

    const [response] = await client.updateAgent(request);

    console.log(`Agent Name: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`Display Name: ${response.displayName}`);
  } catch (err) {
    console.error(
      `error: updateAgent failed for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateAgent };
// [END dialogflow_v3beta1_agents_agent_update]