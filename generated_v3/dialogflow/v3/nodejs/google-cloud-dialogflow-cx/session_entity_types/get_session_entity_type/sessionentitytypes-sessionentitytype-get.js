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

// [START dialogflow_v3_sessionentitytypes_sessionentitytype_get]
'use strict';

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx');

/**
 * Retrieves the specified session entity type from an active conversation session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen unique identifier for the user session.
 * @param {string} entityTypeId - The identifier of the session entity type, matching the custom entity type being overridden or supplemented.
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

    console.log(`Session entity type name: ${response.name}`);
    console.log(`Entity override mode: ${response.entityOverrideMode}`);
    if (response.entities && response.entities.length > 0) {
      console.log(`Entities count: ${response.entities.length}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to retrieve session entity type (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, sessionId=${sessionId}, entityTypeId=${entityTypeId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = { getSessionEntityType };
// [END dialogflow_v3_sessionentitytypes_sessionentitytype_get]