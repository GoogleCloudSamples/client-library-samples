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

// [START ces_v1beta_agentservice_tool_create]
'use strict';

const {v1beta} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AgentServiceClient();

/**
 * Creates a tool in a Customer Engagement Suite (CES) app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID where the CES app is deployed.
 * @param {string} appId - The ID of the parent app in which to create the tool.
 * @param {string} [toolId] - The unique ID to assign to the tool.
 */
async function createTool(projectId, locationId, appId, toolId) {
  try {
    const tool = {
      clientFunction: {
        name: 'example-client-function',
        description: 'Executes a client-side function.',
      },
    };
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
      tool,
      ...(toolId ? {toolId} : {}),
    };

    const [response] = await client.createTool(request);

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds !== undefined) {
      const created = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${created}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: tool already exists (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message}`,
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: parent app not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message}`,
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message}`,
      );
    } else {
      console.error(
        `error: failed to create tool (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message}`,
      );
    }
    throw err;
  }
}

module.exports = { createTool };
// [END ces_v1beta_agentservice_tool_create]