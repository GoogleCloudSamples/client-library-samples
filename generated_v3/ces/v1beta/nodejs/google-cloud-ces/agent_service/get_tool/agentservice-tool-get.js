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

// [START ces_v1beta_agentservice_tool_get]
'use strict';

const {v1beta} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AgentServiceClient();

/**
 * Retrieves a tool from a Customer Engagement Suite (CES) app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID (for example, 'us-central1').
 * @param {string} appId - The ID of the parent CES App.
 * @param {string} toolId - The ID of the tool to retrieve.
 */
async function getTool(projectId, locationId, appId, toolId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/tools/${toolId}`;
    const request = {
      name,
    };

    const [response] = await client.getTool(request);
    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      const createdAt = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (response.executionType !== undefined) {
      console.log(`Execution Type: ${response.executionType}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: tool not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to get tool (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getTool };
// [END ces_v1beta_agentservice_tool_get]