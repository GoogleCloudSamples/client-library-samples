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

// [START ces_v1beta_agentservice_agent_create]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Creates an agent under a parent CES application.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the CES app (for example, 'us-central1').
 * @param {string} appId - The ID of the parent app.
 * @param {string} agentId - The ID to use for the agent. If omitted, a unique ID is automatically assigned by the server.
 */
async function createAgent(projectId, locationId, appId, agentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const agent = {
      displayName: 'Customer Service Agent',
      instruction: 'Assist customers with billing and account inquiries politely.',
    };

    const request = {
      parent,
      agent,
    };
    if (agentId) {
      request.agentId = agentId;
    }

    const [createdAgent] = await client.createAgent(request);
    console.log(`Created agent: ${createdAgent.name}`);
    if (createdAgent.displayName) {
      console.log(`Display Name: ${createdAgent.displayName}`);
    }
    if (createdAgent.createTime && createdAgent.createTime.seconds) {
      console.log(
        `Creation Date: ${new Date(Number(createdAgent.createTime.seconds) * 1000).toISOString()}`
      );
    }
    if (createdAgent.instruction) {
      console.log(`Instruction: ${createdAgent.instruction}`);
    }
  } catch (err) {
    console.error(
      `error: createAgent failed for project=${projectId} location=${locationId} app=${appId} agent=${agentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createAgent };
// [END ces_v1beta_agentservice_agent_create]