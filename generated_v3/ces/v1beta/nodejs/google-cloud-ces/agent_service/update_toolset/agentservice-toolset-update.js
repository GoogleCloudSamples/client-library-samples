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

// [START ces_v1beta_agentservice_toolset_update]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Use the updateToolset method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the CES app containing the toolset.
 * @param {string} toolsetId - The ID of the toolset to update.
 */
async function updateToolset(projectId, locationId, appId, toolsetId) {
  try {
    const toolset = {
      name: `projects/${projectId}/locations/${locationId}/apps/${appId}/toolsets/${toolsetId}`,
      description: 'Updated toolset description.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateToolset({
      toolset,
      updateMask,
    });

    console.log(`Updated toolset: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Toolset not found (project=${projectId}, location=${locationId}, app=${appId}, toolset=${toolsetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, app=${appId}, toolset=${toolsetId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update toolset (project=${projectId}, location=${locationId}, app=${appId}, toolset=${toolsetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateToolset };
// [END ces_v1beta_agentservice_toolset_update]