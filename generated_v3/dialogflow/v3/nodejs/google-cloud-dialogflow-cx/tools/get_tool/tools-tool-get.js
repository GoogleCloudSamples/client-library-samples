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

// [START dialogflow_v3_tools_tool_get]
'use strict';

const {ToolsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Retrieves a Dialogflow CX tool by resource name.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - ID of the Agent (for example, 'example-agent-id')
 * @param {string} toolId - ID of the Tool (for example, 'example-tool-id')
 */
async function getTool(projectId, locationId, agentId, toolId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new ToolsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}`;

    const request = {
      name,
    };

    // Execute the request to retrieve tool metadata
    const [tool] = await client.getTool(request);

    console.log(`Description: ${tool.description}`);
    console.log(`Display Name: ${tool.displayName}`);
    console.log(`Resource ID: ${tool.name}`);
    console.log(`Tool Type: ${tool.toolType}`);
  } catch (err) {
    console.error(
      `error: getTool failed (project_id=${projectId}, location_id=${locationId}, agent_id=${agentId}, tool_id=${toolId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getTool };
// [END dialogflow_v3_tools_tool_get]