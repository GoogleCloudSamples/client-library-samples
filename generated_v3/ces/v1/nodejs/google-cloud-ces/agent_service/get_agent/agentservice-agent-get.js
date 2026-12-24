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

// [START ces_v1_agentservice_agent_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: true});

/**
 * Retrieve details of an existing CES agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the CES App containing the agent.
 * @param {string} agentId - The ID of the Agent to retrieve.
 */
async function getAgent(projectId, locationId, appId, agentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/agents/${agentId}`;

    const [agent] = await client.getAgent({name});

    console.log(`Agent Name: ${agent.name}`);
    if (agent.createTime && agent.createTime.seconds) {
      console.log(
        `Creation Time: ${new Date(Number(agent.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`Display Name: ${agent.displayName}`);
  } catch (err) {
    console.error(
      `error: Failed to retrieve agent ${agentId} in project ${projectId}, location ${locationId}, app ${appId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getAgent };
// [END ces_v1_agentservice_agent_get]