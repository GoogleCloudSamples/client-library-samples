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

// [START dialogflow_v3_tools_tool_create]
'use strict';

const {ToolsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a tool in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent (for example, 'example-agent-id')
 */
async function createTool(projectId, locationId, agentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new ToolsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const inputSchema = {
      type: 'object',
      properties: {
        parameter: {
          type: 'string',
        },
      },
    };

    const tool = {
      displayName: 'example-tool',
      description: 'Executes client-side function calls.',
      functionSpec: {
        inputSchema,
      },
    };

    const request = {
      parent,
      tool,
    };

    const [response] = await client.createTool(request);
    console.log(`Tool created successfully: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Tool Type: ${response.toolType}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Tool already exists in project=${projectId} location=${locationId} agent=${agentId}: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Parent agent not found in project=${projectId} location=${locationId} agent=${agentId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument for project=${projectId} location=${locationId} agent=${agentId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Tool creation failed in project=${projectId} location=${locationId} agent=${agentId} (code ${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createTool };
// [END dialogflow_v3_tools_tool_create]