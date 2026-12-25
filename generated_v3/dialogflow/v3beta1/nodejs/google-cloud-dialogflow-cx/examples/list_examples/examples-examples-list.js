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

// [START dialogflow_v3beta1_examples_examples_list]

const {ExamplesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Lists examples for a Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} playbookId - The server-generated ID of the playbook to list examples from.
 */
async function listExamples(projectId, locationId, agentId, playbookId) {
  try {
    const clientOptions =
      locationId && locationId !== 'global'
        ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
        : {};
    const client = new ExamplesClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}`;

    const [examples] = await client.listExamples({parent});

    console.log(`Listed ${examples.length} example(s) for playbook ${playbookId}:`);
    for (const example of examples) {
      console.log(`- ${example.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListExamples request failed for playbook ${playbookId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_examples_examples_list]

module.exports = { listExamples };