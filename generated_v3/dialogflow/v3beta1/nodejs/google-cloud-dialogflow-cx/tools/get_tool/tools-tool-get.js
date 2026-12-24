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

// [START dialogflow_v3beta1_tools_tool_get]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Dialogflow CX tool.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - Google Cloud region where the agent is located (for example, 'us-central1').
 * @param {string} agentId - Server-generated ID of the Dialogflow CX agent.
 * @param {string} toolId - Server-generated ID of the tool to retrieve.
 */
async function getTool(projectId, locationId, agentId, toolId) {
  const clientOptions = locationId === 'global' ? {} : {
    apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
  };
  const client = new v3beta1.ToolsClient(clientOptions);
  const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}`;

  try {
    const request = {
      name,
    };

    const [tool] = await client.getTool(request);

    console.log(`Retrieved tool: ${tool.name}`);
    console.log(`Description: ${tool.description}`);
    console.log(`Display name: ${tool.displayName}`);
    console.log(`Tool type: ${tool.toolType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: tool not found (project=${projectId}, location=${locationId}, agent=${agentId}, tool=${toolId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing tool (project=${projectId}, location=${locationId}, agent=${agentId}, tool=${toolId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for tool (project=${projectId}, location=${locationId}, agent=${agentId}, tool=${toolId}): ${err.message}`);
    } else {
      console.error(`error: failed to retrieve tool (project=${projectId}, location=${locationId}, agent=${agentId}, tool=${toolId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getTool};
// [END dialogflow_v3beta1_tools_tool_get]