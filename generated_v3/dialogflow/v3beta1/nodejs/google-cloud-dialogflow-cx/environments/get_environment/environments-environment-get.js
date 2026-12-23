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

// [START dialogflow_v3beta1_environments_environment_get]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieve a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - ID of the Agent (for example, 'example-agent-id')
 * @param {string} environmentId - ID of the Environment (for example, 'example-environment-id')
 */
async function getEnvironment(projectId, locationId, agentId, environmentId) {
  const clientOptions =
    locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EnvironmentsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

    const request = {
      name,
    };

    const [response] = await client.getEnvironment(request);

    console.log(`Environment name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Environment not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, environmentId=${environmentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, environmentId=${environmentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, environmentId=${environmentId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, environmentId=${environmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getEnvironment };
// [END dialogflow_v3beta1_environments_environment_get]