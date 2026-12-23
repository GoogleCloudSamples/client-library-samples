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

// [START dialogflow_v3_experiments_start_experiment]
'use strict';

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Starts a Dialogflow CX experiment in DRAFT state.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent (for example, 'example-agent-id').
 * @param {string} environmentId - The unique identifier of the Dialogflow CX environment (for example, 'example-environment-id').
 * @param {string} experimentId - The unique identifier of the Dialogflow CX experiment (for example, 'example-experiment-id').
 */
async function startExperiment(projectId, locationId, agentId, environmentId, experimentId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new ExperimentsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`;
    const request = {
      name,
    };

    const [response] = await client.startExperiment(request);

    console.log(`Started experiment: ${response.name}`);
    console.log(`Experiment state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to start experiment (project_id=${projectId}, location=${locationId}, agent_id=${agentId}, environment_id=${environmentId}, experiment_id=${experimentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { startExperiment };
// [END dialogflow_v3_experiments_start_experiment]