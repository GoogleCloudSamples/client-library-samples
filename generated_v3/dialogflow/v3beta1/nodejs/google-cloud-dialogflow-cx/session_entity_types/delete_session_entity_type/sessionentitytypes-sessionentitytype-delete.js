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

// [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_delete]
'use strict';

const { v3beta1 } = require('@google-cloud/dialogflow-cx');

const { SessionEntityTypesClient } = v3beta1;

/**
 * Deletes a Dialogflow CX session entity type.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the agent is located (for example, 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent (for example, 'example-agent-id').
 * @param {string} sessionId - The ID of the session (for example, 'example-session-id').
 * @param {string} entityTypeId - The ID of the entity type (for example, 'example-entitytype-id').
 */
async function deleteSessionEntityType(projectId, locationId, agentId, sessionId, entityTypeId) {
  const clientOptions = locationId === 'global' ? {} : { apiEndpoint: `${locationId}-dialogflow.googleapis.com` };
  const client = new SessionEntityTypesClient(clientOptions);

  const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}/entityTypes/${entityTypeId}`;
  const request = {
    name,
  };

  try {
    await client.deleteSessionEntityType(request);
    console.log(`Deleted session entity type: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete session entity type for project=${projectId} location=${locationId} agent=${agentId} session=${sessionId} entityType=${entityTypeId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { deleteSessionEntityType };
// [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_delete]