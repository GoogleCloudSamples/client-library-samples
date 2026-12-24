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

// [START dialogflow_v3beta1_examples_example_delete]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');

/**
 * Deletes a playbook example in Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID (for example, 'global', 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} playbookId - The server-generated ID of the playbook containing the example.
 * @param {string} exampleId - The server-generated ID of the playbook example to delete.
 */
async function deleteExample(projectId, locationId, agentId, playbookId, exampleId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new v3beta1.ExamplesClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}/examples/${exampleId}`;

    const request = {
      name,
    };

    await client.deleteExample(request);
    console.log(`Deleted example: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to delete example ${exampleId} in project ${projectId}, location ${locationId}, agent ${agentId}, playbook ${playbookId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteExample };
// [END dialogflow_v3beta1_examples_example_delete]