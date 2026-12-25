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

// [START dialogflow_v3beta1_generators_generator_get]

const {GeneratorsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a generator in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is hosted.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} generatorId - The server-generated ID of the generator.
 */
async function getGenerator(projectId, locationId, agentId, generatorId) {
  try {
    const client = new GeneratorsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/generators/${generatorId}`;

    const [generator] = await client.getGenerator({name});

    console.log(`Retrieved generator: ${generator.name}`);
    console.log(`Display name: ${generator.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetGenerator request failed for generator ${generatorId} in agent ${agentId}, location ${locationId}, and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_generators_generator_get]

module.exports = { getGenerator };