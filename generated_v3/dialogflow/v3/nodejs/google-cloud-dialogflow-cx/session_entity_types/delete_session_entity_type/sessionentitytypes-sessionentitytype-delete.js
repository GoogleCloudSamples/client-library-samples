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

// [START dialogflow_v3_sessionentitytypes_sessionentitytype_delete]

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a session entity type in Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen identifier of the session.
 * @param {string} entityTypeId - The identifier of the session entity type.
 */
async function deleteSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new SessionEntityTypesClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}/entityTypes/${entityTypeId}`;

    await client.deleteSessionEntityType({name});
    console.log(`Deleted session entity type: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteSessionEntityType request failed for session entity type ${entityTypeId} in session ${sessionId}, agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_sessionentitytypes_sessionentitytype_delete]

module.exports = { deleteSessionEntityType };