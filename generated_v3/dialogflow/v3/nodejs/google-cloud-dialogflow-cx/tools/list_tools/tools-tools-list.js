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

// [START dialogflow_v3_tools_tools_list]

const {ToolsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Lists tools for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 */
async function listTools(projectId, locationId, agentId) {
  try {
    const client = new ToolsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      parent,
    };

    const [tools] = await client.listTools(request);

    for (const tool of tools) {
      console.log(`Tool: ${tool.displayName} (${tool.name})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the principal has sufficient access permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListTools failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_tools_tools_list]

module.exports = {listTools};