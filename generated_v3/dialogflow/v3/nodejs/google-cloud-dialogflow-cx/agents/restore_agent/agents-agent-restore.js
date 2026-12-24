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

// [START dialogflow_v3_agents_restore_agent]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Restores a Dialogflow CX agent from a Cloud Storage URI.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - ID of the Agent (for example, 'example-agent-id').
 * @param {string} agentUri - The Google Cloud Storage URI to restore the agent from (for example, 'gs://example-bucket/agent.zip').
 */
async function restoreAgent(projectId, locationId, agentId, agentUri) {
  try {
    const clientOptions =
      locationId && locationId !== 'global'
        ? { apiEndpoint: `${locationId}-dialogflow.googleapis.com` }
        : {};
    const regionalClient = new AgentsClient(clientOptions);
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      name,
      agentUri,
    };

    // RestoreAgent initiates a long-running operation that replaces existing agent resources.
    const [operation] = await regionalClient.restoreAgent(request);
    console.log(`Waiting for operation ${operation.name} to complete...`);

    await operation.promise();
    console.log(`Agent restored successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: agent or Cloud Storage URI not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, agentUri=${agentUri}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, agentUri=${agentUri}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing resource (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, agentUri=${agentUri}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, agentUri=${agentUri}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { restoreAgent };
// [END dialogflow_v3_agents_restore_agent]