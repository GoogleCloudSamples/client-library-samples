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

// [START discoveryengine_v1beta_conversationalsearchservice_conversation_update]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');

const client = new ConversationalSearchServiceClient();

/**
 * Updates the state of a Discovery Engine conversation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, such as 'global'.
 * @param {string} dataStoreId - The ID of the data store.
 * @param {string} conversationId - The ID of the conversation to update.
 */
async function updateConversation(projectId, locationId, dataStoreId, conversationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/conversations/${conversationId}`;

    const conversation = {
      name,
      state: 'COMPLETED',
    };

    const updateMask = {
      paths: ['state'],
    };

    const request = {
      conversation,
      updateMask,
    };

    const [response] = await client.updateConversation(request);

    console.log(`Updated conversation: ${response.name}`);
    console.log(`Current state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to update conversation ${conversationId} in dataStore ${dataStoreId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateConversation };
// [END discoveryengine_v1beta_conversationalsearchservice_conversation_update]