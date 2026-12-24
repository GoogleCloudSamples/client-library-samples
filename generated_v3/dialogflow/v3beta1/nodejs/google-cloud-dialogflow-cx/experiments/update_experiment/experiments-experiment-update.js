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

// [START dialogflow_v3beta1_experiments_experiment_update]

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates an existing Dialogflow CX experiment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Dialogflow CX agent.
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} environmentId - The ID of the Dialogflow CX environment.
 * @param {string} experimentId - The ID of the experiment to update.
 */
async function updateExperiment(projectId, locationId, agentId, environmentId, experimentId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new ExperimentsClient(clientOptions);

    const experiment = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`,
      description: 'Updated experiment description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateExperiment({
      experiment,
      updateMask,
    });

    console.log(`Updated experiment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: updateExperiment request failed for experiment ${experimentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_experiments_experiment_update]

module.exports = { updateExperiment };