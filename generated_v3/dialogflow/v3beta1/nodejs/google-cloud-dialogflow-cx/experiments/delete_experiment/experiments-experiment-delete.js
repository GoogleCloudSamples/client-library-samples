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

// [START dialogflow_v3beta1_experiments_experiment_delete]

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes an experiment in Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} environmentId - The unique identifier of the Dialogflow CX environment containing the experiment.
 * @param {string} experimentId - The unique identifier of the Dialogflow CX experiment to delete. Sourced from an existing experiment.
 */
async function deleteExperiment(projectId, locationId, agentId, environmentId, experimentId) {
  try {
    const client = new ExperimentsClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`;
    const request = {
      name,
    };

    await client.deleteExperiment(request);
    console.log(`Deleted experiment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteExperiment request failed for experiment ${experimentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_experiments_experiment_delete]

module.exports = { deleteExperiment };