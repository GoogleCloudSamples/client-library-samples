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

// [START dialogflow_v3_tools_toolversion_create]

const {ToolsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a tool version for a Dialogflow CX tool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} toolId - The unique identifier of the tool.
 */
async function createToolVersion(projectId, locationId, agentId, toolId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new ToolsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}`;
    const toolVersion = {
      displayName: 'version-1',
    };

    const [response] = await client.createToolVersion({
      parent,
      toolVersion,
    });

    console.log(`Created tool version: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique display name for the tool version: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateToolVersion request failed for tool ${toolId} in agent ${agentId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_tools_toolversion_create]

module.exports = { createToolVersion };