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

// [START dialogflow_v3_sessionentitytypes_sessionentitytype_update]
'use strict';

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates the specified session entity type.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The unique ID of the Dialogflow CX agent.
 * @param {string} sessionId - The unique identifier of the user session.
 * @param {string} entityTypeId - The identifier of the session entity type matching the custom entity type to override or supplement.
 */
async function updateSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  const clientOptions = locationId && locationId !== 'global'
    ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
    : {};
  const client = new SessionEntityTypesClient(clientOptions);

  try {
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
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Session entity type not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`API transaction failed with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateSessionEntityType };
// [END dialogflow_v3_sessionentitytypes_sessionentitytype_update]