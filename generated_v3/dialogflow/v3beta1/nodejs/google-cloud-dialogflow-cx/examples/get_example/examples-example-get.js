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

// [START dialogflow_v3beta1_examples_example_get]
'use strict';

const {ExamplesClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a specified example from a playbook.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Agent. Read from an existing Agent resource.
 * @param {string} playbookId - The server-generated ID of the Playbook. Read from an existing Playbook resource.
 * @param {string} exampleId - The server-generated ID of the Example. Read from an existing Example resource or ListExamples response.
 */
async function getExample(projectId, locationId, agentId, playbookId, exampleId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new ExamplesClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}/examples/${exampleId}`;

    const request = {
      name,
    };

    const [response] = await client.getExample(request);
    console.log(`Retrieved example: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Example resource not found (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}, example=${exampleId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}, example=${exampleId}): ${err.message}`);
    } else {
      console.error(`error: RPC failed (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}, example=${exampleId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getExample };
// [END dialogflow_v3beta1_examples_example_get]