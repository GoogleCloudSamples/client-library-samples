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

// [START dialogflow_v3beta1_entitytypes_entitytype_get]

const {EntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves the specified Dialogflow CX entity type.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} entityTypeId - The server-generated ID of the entity type.
 */
async function getEntityType(projectId, locationId, agentId, entityTypeId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new EntityTypesClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/entityTypes/${entityTypeId}`;
    const request = {
      name,
    };

    const [entityType] = await client.getEntityType(request);

    console.log(`Retrieved entity type: ${entityType.displayName}`);
    console.log(`Resource name: ${entityType.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetEntityType request failed for entity type ${entityTypeId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_entitytypes_entitytype_get]

module.exports = { getEntityType };