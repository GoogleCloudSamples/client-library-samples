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

// [START ces_v1_agentservice_tool_delete]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Deletes a tool from an Agent Service app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region ID (for example, 'us-central1').
 * @param {string} appId - The ID of the CES parent app (caller-chosen or server-assigned).
 * @param {string} toolId - The ID of the tool to delete (caller-chosen or server-assigned).
 */
async function deleteTool(projectId, locationId, appId, toolId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/tools/${toolId}`;
    const request = {
      name,
    };

    await client.deleteTool(request);
    console.log(`Tool successfully deleted: ${name}`);
  } catch (err) {
    console.error(
      `error: deleteTool failed for project_id=${projectId} location_id=${locationId} app_id=${appId} tool_id=${toolId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { deleteTool };
// [END ces_v1_agentservice_tool_delete]