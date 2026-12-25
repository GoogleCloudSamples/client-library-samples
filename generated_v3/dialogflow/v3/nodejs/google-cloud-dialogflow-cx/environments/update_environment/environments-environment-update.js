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

// [START dialogflow_v3_environments_environment_update]

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location/region ID of the Dialogflow CX agent.
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} environmentId - The ID of the Dialogflow CX environment to update.
 */
async function updateEnvironment(projectId, locationId, agentId, environmentId) {
  try {
    const client = new EnvironmentsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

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
    const [response] = await operation.promise();

    console.log(`Updated environment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateEnvironment request failed for environment ${environmentId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_environments_environment_update]

module.exports = { updateEnvironment };