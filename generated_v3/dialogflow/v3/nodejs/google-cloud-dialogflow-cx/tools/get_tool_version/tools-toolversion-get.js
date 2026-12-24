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

// [START dialogflow_v3_tools_toolversion_get]
'use strict';

const {ToolsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Retrieves a specific version of a Dialogflow CX tool.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent. Read from an existing Agent resource or list response (for example, 'example-agent-id').
 * @param {string} toolId - The server-generated ID of the Tool. Read from an existing Tool resource or list response (for example, 'example-tool-id').
 * @param {string} versionId - The server-generated ID of the ToolVersion. Read from an existing ToolVersion resource or list response (for example, '1' or 'example-version-id').
 */
async function getToolVersion(projectId, locationId, agentId, toolId, versionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new ToolsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}/versions/${versionId}`;
    const request = {
      name,
    };

    const [response] = await client.getToolVersion(request);

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    if (response.tool && response.tool.name) {
      console.log(`Tool Name: ${response.tool.name}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to retrieve tool version for project=${projectId}, location=${locationId}, agent=${agentId}, tool=${toolId}, version=${versionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getToolVersion };
// [END dialogflow_v3_tools_toolversion_get]