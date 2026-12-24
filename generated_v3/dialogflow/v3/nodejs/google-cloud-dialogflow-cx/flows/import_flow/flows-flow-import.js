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

// [START dialogflow_v3_flows_import_flow]

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Imports a flow into a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent to import the flow into.
 */
async function importFlow(projectId, locationId, agentId) {
  try {
    const apiEndpoint =
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`;
    const client = new FlowsClient({apiEndpoint});

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    // Export the default start flow to obtain a valid flow archive for import.
    const [exportOperation] = await client.exportFlow({
      name: `${parent}/flows/00000000-0000-0000-0000-000000000000`,
    });
    const [exportResponse] = await exportOperation.promise();
    const flowContent = exportResponse.flowContent;

    const request = {
      parent,
      flowContent,
    };

    // ImportFlow is a long-running operation; wait for it to complete.
    const [operation] = await client.importFlow(request);
    const [response] = await operation.promise();

    console.log(`Imported flow: ${response.flow}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportFlow request failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_flows_import_flow]

module.exports = { importFlow };