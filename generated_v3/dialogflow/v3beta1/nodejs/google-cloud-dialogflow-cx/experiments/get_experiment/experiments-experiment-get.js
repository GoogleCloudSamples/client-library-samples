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

// [START dialogflow_v3beta1_experiments_experiment_get]

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves the specified Dialogflow CX experiment.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId The server-generated ID of the Dialogflow CX agent.
 * @param {string} environmentId The ID of the Dialogflow CX environment.
 * @param {string} experimentId The server-generated ID of the Dialogflow CX experiment.
 */
async function getExperiment(
  projectId,
  locationId,
  agentId,
  environmentId,
  experimentId
) {
  try {
    const apiEndpoint =
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`;
    const client = new ExperimentsClient({apiEndpoint});

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`;

    const request = {
      name,
    };

    const [experiment] = await client.getExperiment(request);

    console.log(`Experiment name: ${experiment.name}`);
    console.log(`Display name: ${experiment.displayName}`);
    console.log(`State: ${experiment.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetExperiment request failed for experiment ${experimentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_experiments_experiment_get]

module.exports = {getExperiment};