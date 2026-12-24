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

// [START dialogflow_v3beta1_tools_toolversions_list]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const {ToolsClient} = v3beta1;

/**
 * Lists tool versions for a Dialogflow CX tool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} toolId - The ID of the Tool whose versions are being listed.
 */
async function listToolVersions(projectId, locationId, agentId, toolId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new ToolsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/tools/${toolId}`;

    const request = {
      parent,
    };

    const [toolVersions] = await client.listToolVersions(request);

    if (!toolVersions || toolVersions.length === 0) {
      console.log('No tool versions found.');
      return;
    }

    console.log(`Found ${toolVersions.length} tool version(s):`);
    for (const toolVersion of toolVersions) {
      console.log(`Tool version name: ${toolVersion.name}`);
      console.log(`Display name: ${toolVersion.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, toolId=${toolId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, toolId=${toolId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid request argument (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, toolId=${toolId}): ${err.message}`);
    } else {
      console.error(`error: listToolVersions failed (code=${err.code}, projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, toolId=${toolId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listToolVersions };
// [END dialogflow_v3beta1_tools_toolversions_list]