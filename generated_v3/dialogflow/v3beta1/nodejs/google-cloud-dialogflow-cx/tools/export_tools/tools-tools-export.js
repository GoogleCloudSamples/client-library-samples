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

// [START dialogflow_v3beta1_tools_export_tools]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');
const {ToolsClient} = v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Exports Dialogflow CX tools inline for an agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the agent, read from an existing agent (for example, via ListAgents).
 * @param {string} toolId - The server-generated ID of the tool to export, read from an existing tool (for example, via ListTools).
 */
async function exportTools(projectId, locationId, agentId, toolId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new ToolsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const tools = [
      `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}`,
    ];
    const toolsContentInline = true;

    const request = {
      parent,
      tools,
      toolsContentInline,
    };

    const [operation] = await client.exportTools(request);
    const [response] = await operation.promise();

    console.log(`Export tools operation completed for parent: ${parent}`);
    if (response.toolsContent) {
      console.log('Inline tool content exported successfully.');
    }
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.INVALID_ARGUMENT ||
      err.code === status.PERMISSION_DENIED ||
      err.code !== undefined
    ) {
      console.error(
        `error: exportTools failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, toolId=${toolId}, code=${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { exportTools };
// [END dialogflow_v3beta1_tools_export_tools]