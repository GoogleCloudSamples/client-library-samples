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

// [START ces_v1_agentservice_agent_update]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Updates an agent description in the Customer Engagement Suite (CES).
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID (for example, 'us-central1').
 * @param {string} appId - The ID of the parent CES application.
 * @param {string} agentId - The ID of the existing agent to update.
 */
async function updateAgent(projectId, locationId, appId, agentId) {
  try {
    const agent = {
      name: `projects/${projectId}/locations/${locationId}/apps/${appId}/agents/${agentId}`,
      description: 'Updated agent description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateAgent({
      agent,
      updateMask,
    });

    console.log(`Updated agent: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`Display Name: ${response.displayName}`);
  } catch (err) {
    console.error(
      `error: updateAgent failed for projectId=${projectId} locationId=${locationId} appId=${appId} agentId=${agentId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { updateAgent };
// [END ces_v1_agentservice_agent_update]