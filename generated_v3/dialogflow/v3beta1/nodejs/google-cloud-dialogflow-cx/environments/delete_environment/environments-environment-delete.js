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

// [START dialogflow_v3beta1_environments_environment_delete]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Deletes a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} environmentId - The server-generated ID of the custom Dialogflow CX environment to delete.
 */
async function deleteEnvironment(projectId, locationId, agentId, environmentId) {
  const clientOptions =
    locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EnvironmentsClient(clientOptions);
  const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

  try {
    await client.deleteEnvironment({name});
    console.log(`Deleted environment: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete environment (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, environmentId=${environmentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {deleteEnvironment};
// [END dialogflow_v3beta1_environments_environment_delete]