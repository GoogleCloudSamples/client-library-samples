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

// [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_get]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');
const {SessionEntityTypesClient} = v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Dialogflow CX session entity type.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, 'example-agent-id').
 * @param {string} sessionId - The caller-chosen unique identifier for the user session (for example, '12345678-abcd-ef01-2345-6789abcdef01').
 * @param {string} entityTypeId - The identifier of the session entity type (for example, 'example-entitytype-id').
 */
async function getSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new SessionEntityTypesClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}/entityTypes/${entityTypeId}`;

    const request = {
      name,
    };

    const [response] = await client.getSessionEntityType(request);

    console.log(`Retrieved session entity type: ${response.name}`);
    console.log(`Entity override mode: ${response.entityOverrideMode}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Session entity type not found (project=${projectId}, location=${locationId}, agent=${agentId}, session=${sessionId}, entityType=${entityTypeId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied retrieving session entity type (project=${projectId}, location=${locationId}, agent=${agentId}, session=${sessionId}, entityType=${entityTypeId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve session entity type (project=${projectId}, location=${locationId}, agent=${agentId}, session=${sessionId}, entityType=${entityTypeId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getSessionEntityType };
// [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_get]