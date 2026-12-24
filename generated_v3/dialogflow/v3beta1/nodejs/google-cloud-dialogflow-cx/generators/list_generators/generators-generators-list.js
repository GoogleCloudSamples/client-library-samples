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

// [START dialogflow_v3beta1_generators_generators_list]
'use strict';

const {GeneratorsClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Lists all generators in the specified Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '12345678-1234-1234-1234-123456789abc').
 */
async function listGenerators(projectId, locationId, agentId) {
  const client = locationId === 'global'
    ? new GeneratorsClient()
    : new GeneratorsClient({apiEndpoint: `${locationId}-dialogflow.googleapis.com`});

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const [generators] = await client.listGenerators({parent});

    for (const generator of generators) {
      const generatorId = generator.name ? generator.name.split('/').pop() : '';
      console.log(`Generator ID: ${generatorId}, Display Name: ${generator.displayName}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to list generators for project=${projectId}, location=${locationId}, agent=${agentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listGenerators };
// [END dialogflow_v3beta1_generators_generators_list]