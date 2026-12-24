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

// [START dialogflow_v3beta1_generators_generator_create]

const {GeneratorsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a generator for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 */
async function createGenerator(projectId, locationId, agentId) {
  try {
    const client = new GeneratorsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const generator = {
      displayName: 'summary-generator',
      promptText: {
        text: 'Summarize the conversation: $conversation',
      },
    };

    const [response] = await client.createGenerator({
      parent,
      generator,
    });

    console.log(`Created generator: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateGenerator request failed for agent ${agentId} in project ${projectId} at location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_generators_generator_create]

module.exports = { createGenerator };