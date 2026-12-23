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

// [START dialogflow_v3beta1_flows_flow_delete]
'use strict';

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID (caller-chosen string, for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent. Read this ID from an existing agent (for example, via ListAgents or the Google Cloud console). Never use an operation name.
 * @param {string} flowId - The server-generated ID of the flow to delete. Read this ID from an existing flow (for example, via ListFlows or CreateFlow). Do not use the default Start Flow ID ('00000000-0000-0000-0000-000000000000') or an operation name.
 */
async function deleteFlow(projectId, locationId, agentId, flowId) {
  const client =
    locationId === 'global'
      ? new FlowsClient()
      : new FlowsClient({apiEndpoint: `${locationId}-dialogflow.googleapis.com`});
  const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

  try {
    const request = {
      name,
    };

    await client.deleteFlow(request);
    console.log(`Deleted flow: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Flow not found for ${name}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Cannot delete default or referenced flow ${name}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for ${name}: ${err.message}`);
    } else {
      console.error(`error: Failed to delete flow ${name}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteFlow };
// [END dialogflow_v3beta1_flows_flow_delete]