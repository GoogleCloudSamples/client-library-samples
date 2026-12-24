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

'use strict';

// [START dialogflow_v3beta1_agents_export_agent]

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new AgentsClient();

/**
 * Use the exportAgent method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the agent to export, obtained from an existing agent resource.
 */
async function exportAgent(projectId, locationId, agentId) {
  try {
    const agentsClient =
      locationId === 'global'
        ? client
        : new AgentsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          });

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      name,
    };

    const [operation] = await agentsClient.exportAgent(request);
    const [response] = await operation.promise();

    console.log(`Agent exported successfully: ${name}`);
    if (response.agentContent) {
      console.log(
        `Exported agent content size: ${response.agentContent.length} bytes`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the agent exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify authorization and ensure sufficient permissions for the agent resource: ${err.message}`
      );
    } else {
      console.error(
        `Error: ExportAgent request failed for agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_agents_export_agent]

module.exports = { exportAgent };