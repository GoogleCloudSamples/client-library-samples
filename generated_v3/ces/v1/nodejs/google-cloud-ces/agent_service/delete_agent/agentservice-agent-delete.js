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

// [START ces_v1_agentservice_agent_delete]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Deletes a specified agent from a Customer Engagement Suite application.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID.
 * @param {string} appId - The ID of the CES App containing the agent.
 * @param {string} agentId - The ID of the Agent to delete.
 */
async function deleteAgent(projectId, locationId, appId, agentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/agents/${agentId}`;
    const request = {
      name,
    };

    await client.deleteAgent(request);
    console.log(`Successfully deleted agent: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Agent not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Operation failed precondition: ${err.message}`);
    } else {
      console.error(`API error encountered: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAgent };
// [END ces_v1_agentservice_agent_delete]