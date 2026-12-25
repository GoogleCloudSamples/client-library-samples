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

// [START dialogflow_v3_agents_agent_delete]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the agent to delete. Obtain this ID from an existing Agent resource (for example, '12345678-abcd-ef01-2345-6789abcdef01').
 */
async function deleteAgent(projectId, locationId, agentId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new AgentsClient(clientOptions);
  const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

  try {
    const request = {
      name,
    };

    await client.deleteAgent(request);
    console.log(`Deleted agent: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: agent not found (${name}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting agent (${name}): ${err.message}`);
    } else {
      console.error(`error: failed to delete agent (${name}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAgent };
// [END dialogflow_v3_agents_agent_delete]