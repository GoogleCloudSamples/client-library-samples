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

// [START dialogflow_v3_generators_generators_list]
'use strict';

const {GeneratorsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Lists all generators in the specified Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the Dialogflow CX agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent, typically obtained from an existing agent resource.
 */
async function listGenerators(projectId, locationId, agentId) {
  const clientOptions =
    locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new GeneratorsClient(clientOptions);

  try {
    // Format the parent resource identifier
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      parent,
    };

    const [generators] = await client.listGenerators(request);

    console.log(`Retrieved ${generators.length} generator(s).`);
    for (const generator of generators) {
      console.log(`Generator Name: ${generator.name}`);
      console.log(`Display Name: ${generator.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`
      );
    } else {
      console.error(
        `error: listGenerators failed for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listGenerators };
// [END dialogflow_v3_generators_generators_list]