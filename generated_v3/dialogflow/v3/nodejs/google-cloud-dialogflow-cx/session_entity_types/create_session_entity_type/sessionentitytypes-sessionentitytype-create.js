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

// [START dialogflow_v3_sessionentitytypes_sessionentitytype_create]
'use strict';

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new SessionEntityTypesClient();

/**
 * Creates a session entity type in a Dialogflow CX session.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent (for example, 'example-agent-id').
 * @param {string} sessionId - The caller-chosen ID of the session (for example, 'example-session-id').
 * @param {string} entityTypeId - The ID of the custom entity type to override or supplement in this session (for example, 'example-entity-type-id').
 */
async function createSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  try {
    const sessionClient =
      locationId === 'global'
        ? client
        : new SessionEntityTypesClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          });

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;

    const sessionEntityType = {
      name: `${parent}/entityTypes/${entityTypeId}`,
      entityOverrideMode: 'ENTITY_OVERRIDE_MODE_OVERRIDE',
      entities: [
        {
          value: 'example-canonical-value',
          synonyms: ['example-canonical-value', 'example-synonym'],
        },
      ],
    };

    const request = {
      parent,
      sessionEntityType,
    };

    const [response] = await sessionClient.createSessionEntityType(request);
    console.log(`Entity Override Mode: ${response.entityOverrideMode}`);
    console.log(`Resource Name: ${response.name}`);
  } catch (err) {
    if (
      err.code === status.ALREADY_EXISTS ||
      err.code === status.NOT_FOUND ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: createSessionEntityType failed (project_id=${projectId}, location=${locationId}, agent_id=${agentId}, session_id=${sessionId}, entity_type_id=${entityTypeId}): ${err.message}`
      );
    } else {
      console.error(
        `error: unexpected failure in createSessionEntityType (project_id=${projectId}, location=${locationId}, agent_id=${agentId}, session_id=${sessionId}, entity_type_id=${entityTypeId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createSessionEntityType };
// [END dialogflow_v3_sessionentitytypes_sessionentitytype_create]