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

// [START dialogflow_v3_flows_export_flow]
'use strict';

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Exports a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent. Read it from an existing Agent resource (for example, from a list or get agent response).
 * @param {string} flowId - The server-generated ID of the Dialogflow CX flow to export (for example, '00000000-0000-0000-0000-000000000000' for the default start flow). Read it from an existing Flow resource.
 */
async function exportFlow(projectId, locationId, agentId, flowId) {
  const clientOptions = locationId && locationId !== 'global'
    ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
    : {};
  const client = new FlowsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    const request = {
      name,
    };

    // ExportFlow initiates a long-running operation
    const [operation] = await client.exportFlow(request);
    const [response] = await operation.promise();

    console.log(`Flow export completed for: ${name}`);
    if (response.flowContent) {
      console.log(`Exported flow content size: ${response.flowContent.length} bytes`);
    } else if (response.flowUri) {
      console.log(`Exported flow stored at: ${response.flowUri}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Flow resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`);
    } else {
      console.error(`error: Export flow failed with status ${err.code} (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportFlow };
// [END dialogflow_v3_flows_export_flow]