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

// [START ces_v1_agentservice_toolset_delete]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Delete a toolset from a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the parent app containing the toolset.
 * @param {string} toolsetId - The ID of the toolset to delete.
 */
async function deleteToolset(projectId, locationId, appId, toolsetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/toolsets/${toolsetId}`;
    const request = {
      name,
    };

    await client.deleteToolset(request);
    console.log(`Deleted toolset: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: toolset not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolsetId=${toolsetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting toolset (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolsetId=${toolsetId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete toolset (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolsetId=${toolsetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteToolset };
// [END ces_v1_agentservice_toolset_delete]