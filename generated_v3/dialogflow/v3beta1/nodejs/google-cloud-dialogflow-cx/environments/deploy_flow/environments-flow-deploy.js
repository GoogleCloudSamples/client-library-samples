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

// [START dialogflow_v3beta1_environments_deploy_flow]

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deploys a flow version to the specified environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX resources are located.
 * @param {string} agentId - The server-generated ID of the agent, read from an existing Dialogflow CX agent.
 * @param {string} environmentId - The server-generated ID of the environment to deploy the flow to.
 * @param {string} flowId - The server-generated ID of the flow containing the version to deploy.
 * @param {string} versionId - The server-generated ID of the flow version to deploy.
 */
async function deployFlow(projectId, locationId, agentId, environmentId, flowId, versionId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new EnvironmentsClient(clientOptions);

  try {
    const environment = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;
    const flow_version = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/versions/${versionId}`;

    const request = {
      environment,
      flowVersion: flow_version,
    };

    // DeployFlow returns a long-running operation; wait for deployment completion.
    const [operation] = await client.deployFlow(request);
    const [response] = await operation.promise();

    console.log(`Flow deployed successfully to environment: ${response.environment?.name || environment}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resources exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeployFlow request failed for environment ${environmentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_environments_deploy_flow]

module.exports = { deployFlow };