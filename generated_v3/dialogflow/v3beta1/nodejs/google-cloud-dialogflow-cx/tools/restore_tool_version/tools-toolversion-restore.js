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

// [START dialogflow_v3beta1_tools_restore_tool_version]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');

/**
 * Restores a tool version to the current tool draft.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} agentId - The ID of the Dialogflow CX Agent.
 * @param {string} toolId - The ID of the Tool.
 * @param {string} versionId - The ID of the ToolVersion.
 */
async function restoreToolVersion(
  projectId,
  locationId,
  agentId,
  toolId,
  versionId
) {
  const clientOptions =
    locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new v3beta1.ToolsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}/versions/${versionId}`;
    const request = {name};

    const [response] = await client.restoreToolVersion(request);
    const restoredTool = response.tool || response;
    console.log(`Tool ID: ${restoredTool.name}`);
    if (restoredTool.displayName) {
      console.log(`Display Name: ${restoredTool.displayName}`);
    }
    if (restoredTool.description) {
      console.log(`Description: ${restoredTool.description}`);
    }
    if (restoredTool.toolType) {
      console.log(`Tool Type: ${restoredTool.toolType}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to restore tool version (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, toolId=${toolId}, versionId=${versionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {restoreToolVersion};
// [END dialogflow_v3beta1_tools_restore_tool_version]