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

// [START dialogflow_v3_generators_generator_update]
'use strict';

const {GeneratorsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates an existing generator in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID of the Dialogflow CX agent (for example, `global` or `us-central1`).
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} generatorId - The unique identifier of the generator to update.
 */
async function updateGenerator(projectId, locationId, agentId, generatorId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new GeneratorsClient(clientOptions);

  try {
    const generator = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/generators/${generatorId}`,
      displayName: 'updated-generator-display-name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateGenerator({
      generator,
      updateMask,
    });

    console.log(`Updated generator: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Generator not found (project=${projectId}, location=${locationId}, agent=${agentId}, generator=${generatorId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, generator=${generatorId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, agent=${agentId}, generator=${generatorId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: API error (${err.code}) (project=${projectId}, location=${locationId}, agent=${agentId}, generator=${generatorId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateGenerator };
// [END dialogflow_v3_generators_generator_update]