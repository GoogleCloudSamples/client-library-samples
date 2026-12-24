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

// [START dialogflow_v3_experiments_experiment_create]

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates an experiment in a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} environmentId - The ID of the Dialogflow CX environment (for example, 'example-environment-id').
 */
async function createExperiment(projectId, locationId, agentId, environmentId) {
  try {
    const apiEndpoint =
      locationId && locationId !== 'global'
        ? `${locationId}-dialogflow.googleapis.com`
        : 'dialogflow.googleapis.com';

    const client = new ExperimentsClient({apiEndpoint});

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;
    const experiment = {
      displayName: 'example-experiment',
      description: 'Example experiment for testing variants',
    };

    const request = {
      parent,
      experiment,
    };

    const [response] = await client.createExperiment(request);
    console.log(`Created experiment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check if the resource already exists or specify a unique name: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateExperiment request failed for environment ${environmentId} in agent ${agentId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_experiments_experiment_create]

module.exports = {createExperiment};