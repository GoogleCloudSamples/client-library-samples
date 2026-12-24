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

// [START dialogflow_v3_entitytypes_entitytype_update]
'use strict';

const {EntityTypesClient} = require('@google-cloud/dialogflow-cx');

/**
 * Updates an entity type in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the Dialogflow CX agent (for example, 'global', 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent. This is a server-generated UUID; read it from an existing agent.
 * @param {string} entityTypeId - The ID of the entity type to update. This is a server-generated UUID; read it from an existing entity type.
 */
async function updateEntityType(projectId, locationId, agentId, entityTypeId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EntityTypesClient(clientOptions);

  try {
    const entityType = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/entityTypes/${entityTypeId}`,
      displayName: 'updated-entity-type',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      entityType,
      updateMask,
    };

    const [response] = await client.updateEntityType(request);

    console.log(`Updated entity type: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Kind: ${response.kind}`);
  } catch (err) {
    console.error(
      `error: Failed to update entity type (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, entityTypeId=${entityTypeId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateEntityType };
// [END dialogflow_v3_entitytypes_entitytype_update]