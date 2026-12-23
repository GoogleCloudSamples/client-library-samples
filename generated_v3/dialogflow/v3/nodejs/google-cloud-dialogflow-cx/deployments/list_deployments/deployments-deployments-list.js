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

// [START dialogflow_v3_deployments_deployments_list]
'use strict';

const {DeploymentsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Lists deployments for a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '12345678-abcd-1234-ef01-1234567890ab').
 * @param {string} environmentId - The server-generated ID of the Dialogflow CX environment (for example, 'abcd1234-ef01-2345-6789-abcdef012345' or 'draft').
 */
async function listDeployments(projectId, locationId, agentId, environmentId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new DeploymentsClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

    const request = {
      parent,
    };

    const [deployments] = await client.listDeployments(request);

    console.log(`Found ${deployments.length} deployment(s) for environment ${environmentId}.`);
    for (const deployment of deployments) {
      console.log(`Deployment: ${deployment.name}`);
      console.log(`State: ${deployment.state}`);
      console.log(`Start Time: ${deployment.startTime ? deployment.startTime.seconds : 'N/A'}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list deployments for project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}, code=${err.code}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listDeployments };
// [END dialogflow_v3_deployments_deployments_list]