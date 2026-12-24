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

// [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_create]
'use strict';

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Creates a session entity type for a Dialogflow CX session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen unique identifier for the user session.
 * @param {string} entityTypeId - The identifier of the custom entity type being overridden or supplemented for the session.
 */
async function createSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;
    const sessionEntityType = {
      name: `${parent}/entityTypes/${entityTypeId}`,
      entityOverrideMode: 1,
      entities: [
        {
          value: 'example-value',
          synonyms: ['example-value', 'example-synonym'],
        },
      ],
    };

    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new SessionEntityTypesClient(clientOptions);

    const [response] = await client.createSessionEntityType({
      parent,
      sessionEntityType,
    });

    console.log(`Created session entity type: ${response.name}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, sessionId=${sessionId}, entityTypeId=${entityTypeId}`;
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Session entity type already exists (${context}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to create session entity type (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createSessionEntityType };
// [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_create]