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

// [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_update]

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates a session entity type in a Dialogflow CX session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (such as 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent, retrieved from an existing agent.
 * @param {string} sessionId - A caller-chosen identifier for the user session (such as a UUID).
 * @param {string} entityTypeId - The server-generated ID of the custom entity type being supplemented or overridden, retrieved from an existing entity type.
 */
async function updateSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  try {
    const client = new SessionEntityTypesClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });

    const sessionEntityType = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}/entityTypes/${entityTypeId}`,
      entityOverrideMode: 'ENTITY_OVERRIDE_MODE_OVERRIDE',
    };
    const updateMask = {
      paths: ['entity_override_mode'],
    };

    const request = {
      sessionEntityType,
      updateMask,
    };

    const [response] = await client.updateSessionEntityType(request);
    console.log(`Updated session entity type: ${response.name}`);
    console.log(`Entity override mode: ${response.entityOverrideMode}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateSessionEntityType request failed for session entity type ${entityTypeId} in session ${sessionId}, agent ${agentId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_update]

module.exports = {updateSessionEntityType};