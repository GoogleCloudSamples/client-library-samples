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

// [START dialogflow_v3_flows_flow_delete]
'use strict';

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Use the deleteFlow method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - Server-generated unique identifier of the Dialogflow CX agent.
 * @param {string} flowId - Server-generated unique identifier of the flow to delete.
 */
async function deleteFlow(projectId, locationId, agentId, flowId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new FlowsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;
    const request = {
      name,
    };

    await client.deleteFlow(request);
    console.log(`Deleted flow: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Flow not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Flow deletion precondition failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to delete flow (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteFlow };
// [END dialogflow_v3_flows_flow_delete]