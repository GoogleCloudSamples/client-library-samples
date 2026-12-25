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

// [START dialogflow_v3_agents_export_agent]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Exports a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - Server-generated ID of the agent to export (for example, '00000000-0000-0000-0000-000000000000'). Retrieve this ID from an existing agent via ListAgents or CreateAgent.
 */
async function exportAgent(projectId, locationId, agentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new AgentsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      name,
      dataFormat: 'BLOB',
    };

    // Initiate the export operation
    const [operation] = await client.exportAgent(request);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Agent exported successfully: ${name}`);
    if (response.agentContent) {
      console.log(
        `Exported agent package size: ${response.agentContent.length} bytes`
      );
    }
  } catch (err) {
    console.error(
      `error: failed to export agent ${agentId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { exportAgent };
// [END dialogflow_v3_agents_export_agent]