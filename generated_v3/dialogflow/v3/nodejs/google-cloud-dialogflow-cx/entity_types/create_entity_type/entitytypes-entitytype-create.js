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

// [START dialogflow_v3_entitytypes_entitytype_create]

const {EntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates an entity type for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent is located.
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 */
async function createEntityType(projectId, locationId, agentId) {
  try {
    const client = new EntityTypesClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const entityType = {
      displayName: 'size',
      kind: 'KIND_MAP',
      entities: [
        {
          value: 'small',
          synonyms: ['small', 'compact'],
        },
      ],
    };

    const request = {
      parent,
      entityType,
    };

    const [response] = await client.createEntityType(request);
    console.log(`Created entity type: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique display name or delete the existing entity type before retrying: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent agent exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateEntityType failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_entitytypes_entitytype_create]

module.exports = { createEntityType };