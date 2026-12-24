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

// [START discoveryengine_v1beta_conversationalsearchservice_session_update]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new ConversationalSearchServiceClient();

/**
 * Updates the display name of an existing Discovery Engine session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the data store (for example, 'global').
 * @param {string} dataStoreId - The unique identifier of the data store.
 * @param {string} sessionId - The unique identifier of the session to update.
 */
async function updateSession(projectId, locationId, dataStoreId, sessionId) {
  try {
    const session = {
      name: `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/sessions/${sessionId}`,
      displayName: 'Updated Example Session',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateSession({
      session,
      updateMask,
    });

    console.log(`Updated session: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    console.error(
      `error: Failed to update session ${sessionId} in data store ${dataStoreId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateSession };
// [END discoveryengine_v1beta_conversationalsearchservice_session_update]