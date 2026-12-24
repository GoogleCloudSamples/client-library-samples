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

// [START dialogflow_v3beta1_agents_agents_list]
'use strict';

const {AgentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Lists Dialogflow CX agents in a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listAgents(projectId, locationId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new AgentsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [agents] = await client.listAgents({parent});

    for (const agent of agents) {
      console.log(`Agent Display Name: ${agent.displayName}`);
      console.log(`Agent Name: ${agent.name}`);
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else {
      console.error(`error: API error (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAgents };
// [END dialogflow_v3beta1_agents_agents_list]