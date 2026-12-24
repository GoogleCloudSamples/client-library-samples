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

// [START dialogflow_v3_experiments_stop_experiment]
'use strict';

const {ExperimentsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Stops a running Dialogflow CX experiment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} agentId - Server-generated ID of the Dialogflow CX Agent.
 * @param {string} environmentId - ID of the Environment (for example, 'draft' or a custom environment ID).
 * @param {string} experimentId - Server-generated ID of the Experiment to stop.
 */
async function stopExperiment(projectId, locationId, agentId, environmentId, experimentId) {
  const clientOptions = locationId && locationId !== 'global'
    ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
    : {};
  const client = new ExperimentsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}/experiments/${experimentId}`;

    const request = {
      name,
    };

    const [response] = await client.stopExperiment(request);

    console.log(`Stopped experiment: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Experiment state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to stop experiment '${experimentId}' in environment '${environmentId}' (project: '${projectId}', location: '${locationId}', agent: '${agentId}'): ${err.message}`,
    );
    throw err;
  }
}

module.exports = {stopExperiment};
// [END dialogflow_v3_experiments_stop_experiment]