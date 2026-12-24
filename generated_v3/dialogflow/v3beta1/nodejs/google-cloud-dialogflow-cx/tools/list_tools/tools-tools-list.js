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

// [START dialogflow_v3beta1_tools_tools_list]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');

/**
 * Lists tools for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The ID of the Dialogflow CX agent (server-generated UUID, for example, '12345678-1234-1234-1234-123456789abc').
 */
async function listTools(projectId, locationId, agentId) {
  const clientOptions =
    locationId === 'global'
      ? {}
      : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`};
  const client = new v3beta1.ToolsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const request = {
      parent,
    };

    const [tools] = await client.listTools(request);
    for (const tool of tools) {
      console.log(`Tool: ${tool.name}`);
      console.log(`Display Name: ${tool.displayName}`);
      console.log(`Description: ${tool.description}`);
    }

    if (tools.length === 0) {
      console.log(`No tools found for agent: ${agentId}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to list tools for project=${projectId}, location=${locationId}, agent=${agentId} (code=${err.code}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = {listTools};
// [END dialogflow_v3beta1_tools_tools_list]