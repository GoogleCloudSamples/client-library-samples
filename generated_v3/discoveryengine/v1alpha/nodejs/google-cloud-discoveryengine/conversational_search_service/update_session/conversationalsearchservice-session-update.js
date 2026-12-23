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

// [START discoveryengine_v1alpha_conversationalsearchservice_session_update]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine').v1alpha;

const client = new ConversationalSearchServiceClient();

/**
 * Updates a Discovery Engine session display name.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, such as 'global'.
 * @param {string} dataStoreId - The ID of the DataStore containing the session.
 * @param {string} sessionId - The ID of the session to update.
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
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Name: ${response.name}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to update session ${sessionId} in project ${projectId}, location ${locationId}, dataStore ${dataStoreId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateSession };
// [END discoveryengine_v1alpha_conversationalsearchservice_session_update]