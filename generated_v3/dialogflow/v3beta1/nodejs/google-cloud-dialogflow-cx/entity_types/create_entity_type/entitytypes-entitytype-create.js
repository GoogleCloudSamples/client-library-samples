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

// [START dialogflow_v3beta1_entitytypes_entitytype_create]
'use strict';

const {EntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Create a Dialogflow CX entity type in the specified agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The location/region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '00000000-0000-0000-0000-000000000000'). Retrieve this from an existing agent.
 */
async function createEntityType(projectId, locationId, agentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EntityTypesClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const sampleEntities = [
      {
        value: 'small',
        synonyms: ['small', 'compact'],
      },
      {
        value: 'medium',
        synonyms: ['medium', 'regular'],
      },
      {
        value: 'large',
        synonyms: ['large', 'big'],
      },
    ];

    const entityType = {
      displayName: 'size_type',
      kind: 1, // EntityType.Kind.KIND_MAP
      entities: sampleEntities,
    };

    const request = {
      parent,
      entityType,
    };

    const [response] = await client.createEntityType(request);
    console.log(`Created entity type: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Kind: ${response.kind}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Entity type already exists (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Agent resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createEntityType };
// [END dialogflow_v3beta1_entitytypes_entitytype_create]