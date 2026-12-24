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

// [START dialogflow_v3_experiments_experiment_update]

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates a Dialogflow CX experiment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow CX location ID.
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} environmentId - The ID of the Dialogflow CX environment.
 * @param {string} experimentId - The ID of the Dialogflow CX experiment to update.
 */
async function updateExperiment(projectId, locationId, agentId, environmentId, experimentId) {
  try {
    const client = new ExperimentsClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });

    const updateMask = {
      paths: ['description'],
    };
    const experiment = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`,
      description: 'Updated experiment description',
    };

    const [response] = await client.updateExperiment({
      experiment,
      updateMask,
    });

    console.log(`Updated experiment: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateExperiment failed for experiment ${experimentId} in environment ${environmentId}, agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_experiments_experiment_update]

module.exports = {updateExperiment};