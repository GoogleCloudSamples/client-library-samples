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

// [START ces_v1_agentservice_agents_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Lists agents in a Customer Engagement Suite (CES) app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the CES app.
 */
async function listAgents(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [agents] = await client.listAgents(request);

    for (const agent of agents) {
      console.log(`Agent Name: ${agent.name}`);
      if (agent.createTime && agent.createTime.seconds) {
        const created = new Date(Number(agent.createTime.seconds) * 1000).toISOString();
        console.log(`Creation Date: ${created}`);
      }
      console.log(`Display Name: ${agent.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} app=${appId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} app=${appId}: ${err.message}`);
    } else {
      console.error(`error: listAgents failed for project=${projectId} location=${locationId} app=${appId} (code=${err.code || 'unknown'}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAgents };
// [END ces_v1_agentservice_agents_list]