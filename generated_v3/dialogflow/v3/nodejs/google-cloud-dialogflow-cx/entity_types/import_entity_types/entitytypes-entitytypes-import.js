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

// [START dialogflow_v3_entitytypes_import_entity_types]

const {EntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Imports entity types to a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the agent.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function importEntityTypes(projectId, locationId, agentId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new EntityTypesClient(clientOptions);

    const mergeOption = 'MERGE';
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const entityTypesContent = {
      content: Buffer.from(
        JSON.stringify({
          entityTypes: [
            {
              displayName: 'example-entity-type',
              kind: 'KIND_MAP',
              entities: [
                {
                  value: 'example-value',
                  synonyms: ['example-value', 'example-synonym'],
                },
              ],
            },
          ],
        })
      ),
    };

    const request = {
      parent,
      entityTypesContent,
      mergeOption,
    };

    const [operation] = await client.importEntityTypes(request);
    const [response] = await operation.promise();

    console.log(
      `Imported ${response.entityTypes ? response.entityTypes.length : 0} entity type(s).`
    );
    if (response.entityTypes) {
      for (const entityType of response.entityTypes) {
        console.log(`Imported entity type: ${entityType}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify existing resources or change the conflict resolution settings: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the request payload and parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportEntityTypes request failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_entitytypes_import_entity_types]

module.exports = { importEntityTypes };