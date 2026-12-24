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

// [START dialogflow_v3_sessionentitytypes_sessionentitytypes_list]
'use strict';

const {SessionEntityTypesClient} = require('@google-cloud/dialogflow-cx');

/**
 * Lists session entity types for a Dialogflow CX session.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '00000000-0000-0000-0000-000000000000').
 * @param {string} sessionId - The caller-chosen ID of the session (for example, a UUID or session identifier string).
 */
async function listSessionEntityTypes(projectId, locationId, agentId, sessionId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new SessionEntityTypesClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;

    const request = {
      parent,
    };

    const [sessionEntityTypes] = await client.listSessionEntityTypes(request);

    console.log(`Retrieved ${sessionEntityTypes.length} session entity type(s):`);
    for (const sessionEntityType of sessionEntityTypes) {
      console.log(`- Name: ${sessionEntityType.name}`);
      console.log(`  Override Mode: ${sessionEntityType.entityOverrideMode}`);
      console.log(`  Entities count: ${sessionEntityType.entities ? sessionEntityType.entities.length : 0}`);
    }
  } catch (err) {
    console.error(
      `error: listSessionEntityTypes failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, sessionId=${sessionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { listSessionEntityTypes };
// [END dialogflow_v3_sessionentitytypes_sessionentitytypes_list]