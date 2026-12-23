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

// [START dialogflow_v3beta1_environments_environment_update]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Updates the description of an existing Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1' or 'global').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} environmentId - The unique identifier of the Dialogflow CX environment to update.
 */
async function updateEnvironment(projectId, locationId, agentId, environmentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EnvironmentsClient(clientOptions);

  try {
    const updateMask = {
      paths: ['description'],
    };

    const environment = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`,
      description: 'Updated environment description',
    };

    const [operation] = await client.updateEnvironment({
      environment,
      updateMask,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Description: ${response.description}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Environment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Environment not found (project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument (project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to update environment (project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}, code=${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {updateEnvironment};
// [END dialogflow_v3beta1_environments_environment_update]