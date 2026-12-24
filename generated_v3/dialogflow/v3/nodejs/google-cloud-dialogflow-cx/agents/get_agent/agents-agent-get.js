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

// [START dialogflow_v3_agents_agent_get]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Retrieves a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID where the agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the agent (read from an existing agent, typically a UUID).
 */
async function getAgent(projectId, locationId, agentId) {
  const client =
    locationId === 'global'
      ? new AgentsClient()
      : new AgentsClient({apiEndpoint: `${locationId}-dialogflow.googleapis.com`});

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      name,
    };

    const [agent] = await client.getAgent(request);

    console.log(`Agent Name: ${agent.name}`);
    console.log(`Display Name: ${agent.displayName}`);
    console.log(`Default Language Code: ${agent.defaultLanguageCode}`);
    console.log(`Time Zone: ${agent.timeZone}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve agent (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getAgent };
// [END dialogflow_v3_agents_agent_get]