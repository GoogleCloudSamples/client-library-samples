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

'use strict';

// [START dialogflow_v3beta1_tools_tool_create]

const {ToolsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a tool for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID where the agent resides, such as 'global' or 'us-central1'.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function createTool(projectId, locationId, agentId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new ToolsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const tool = {
      displayName: 'example-tool',
      description: 'Example tool for playbook execution',
      functionSpec: {
        inputSchema: {
          type: 'object',
        },
      },
    };

    const [response] = await client.createTool({
      parent,
      tool,
    });

    console.log(`Created tool: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the tool name is unique or update the existing tool: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the agent exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateTool request failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_tools_tool_create]

module.exports = {createTool};