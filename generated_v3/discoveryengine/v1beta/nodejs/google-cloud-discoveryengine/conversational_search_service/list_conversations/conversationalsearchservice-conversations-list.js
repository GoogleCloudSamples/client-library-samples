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

// [START discoveryengine_v1beta_conversationalsearchservice_conversations_list]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Lists conversations in a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the data store is located (for example, 'global' or 'us-central1').
 * @param {string} dataStoreId - The ID of the DataStore from which to list conversations.
 */
async function listConversations(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const request = {
      parent,
    };

    const [conversations] = await client.listConversations(request);

    console.log(`Retrieved ${conversations.length} conversation(s):`);
    for (const conversation of conversations) {
      console.log(`Conversation name: ${conversation.name}`);
    }
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: listConversations failed (code=${err.code}) for projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}: ${err.message}`
      );
    } else {
      console.error(
        `error: listConversations failed for projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}: ${err.message || err}`
      );
    }
    throw err;
  }
}

module.exports = { listConversations };
// [END discoveryengine_v1beta_conversationalsearchservice_conversations_list]