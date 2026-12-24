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

// [START dialogflow_v3_deployments_deployment_get]

const {DeploymentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a deployment in Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} environmentId - The identifier of the Dialogflow CX environment.
 * @param {string} deploymentId - The server-generated ID of the deployment.
 */
async function getDeployment(projectId, locationId, agentId, environmentId, deploymentId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new DeploymentsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/deployments/${deploymentId}`;
    const request = {
      name,
    };

    const [response] = await client.getDeployment(request);

    console.log(`Deployment name: ${response.name}`);
    console.log(`Deployment state: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetDeployment request failed for deployment ${deploymentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_deployments_deployment_get]

module.exports = { getDeployment };