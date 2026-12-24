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

// [START discoveryengine_v1_conversationalsearchservice_session_update]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Updates a conversational search session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, such as 'global' or a supported multi-region.
 * @param {string} dataStoreId - The unique identifier of the DataStore.
 * @param {string} sessionId - The ID of the Session to update.
 */
async function updateSession(projectId, locationId, dataStoreId, sessionId) {
  try {
    const session = {
      name: `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/sessions/${sessionId}`,
      displayName: 'Updated Session Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      session,
      updateMask,
    };

    const [response] = await client.updateSession(request);
    console.log(`Session name: ${response.name}`);
    console.log(`Updated display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Session not found (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid arguments (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to update session (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateSession };
// [END discoveryengine_v1_conversationalsearchservice_session_update]