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

// [START dialogflow_v3beta1_flows_import_flow]

const {FlowsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Imports a flow into a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} agentId - The server-generated ID of the agent, read from an existing agent.
 */
async function importFlow(projectId, locationId, agentId) {
  try {
    const client = new FlowsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const flowContent = Buffer.from(
      JSON.stringify({
        displayName: 'example-flow',
      })
    );

    const request = {
      parent,
      flowContent,
    };

    // Initiate long-running operation to import the flow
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
        `Error: Verify that the flow does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportFlow request failed for agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_flows_import_flow]

module.exports = {importFlow};