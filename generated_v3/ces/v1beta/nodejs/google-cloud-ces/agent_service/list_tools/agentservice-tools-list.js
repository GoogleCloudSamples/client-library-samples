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

// [START ces_v1beta_agentservice_tools_list]
'use strict';

const {v1beta} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AgentServiceClient();

/**
 * Lists tools for a Customer Engagement Suite app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID for the CES app.
 * @param {string} appId - The ID of the CES app containing the tools.
 */
async function listTools(projectId, locationId, appId) {
  try {
    // Construct the parent resource path from the environment identifiers
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;

    const request = {
      parent,
    };

    const [tools] = await client.listTools(request);

    for (const tool of tools) {
      console.log(`Tool name: ${tool.name}`);
      if (tool.displayName) {
        console.log(`Display name: ${tool.displayName}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`Failed to list tools: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listTools };
// [END ces_v1beta_agentservice_tools_list]