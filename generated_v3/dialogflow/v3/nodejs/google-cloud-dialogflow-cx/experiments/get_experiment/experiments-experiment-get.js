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

// [START dialogflow_v3_experiments_experiment_get]
'use strict';

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Use the getExperiment method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent (for example, '7f57a3e2-8812-4c28-9f24-6380632b49b4').
 * @param {string} environmentId - The ID of the Environment in the agent (for example, 'draft' or a server-generated environment UUID).
 * @param {string} experimentId - The server-generated ID of the Experiment (for example, '9a13b652-3f12-4a57-b081-39cfa3582490').
 */
async function getExperiment(projectId, locationId, agentId, environmentId, experimentId) {
  try {
    const clientOptions = locationId && locationId !== 'global'
      ? { apiEndpoint: `${locationId}-dialogflow.googleapis.com` }
      : {};
    const client = new ExperimentsClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`;

    const request = {
      name,
    };

    const [experiment] = await client.getExperiment(request);

    console.log(`Experiment Name: ${experiment.name}`);
    console.log(`Display Name: ${experiment.displayName}`);
    console.log(`State: ${experiment.state}`);

    return experiment;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Experiment not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getExperiment };
// [END dialogflow_v3_experiments_experiment_get]