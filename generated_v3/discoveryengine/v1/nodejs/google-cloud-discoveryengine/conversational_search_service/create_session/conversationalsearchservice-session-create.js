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

// [START discoveryengine_v1_conversationalsearchservice_session_create]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');

const client = new ConversationalSearchServiceClient();

/**
 * Creates a conversational search session in a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the data store is located (for example, 'global')
 * @param {string} dataStoreId - The ID of the parent data store (for example, 'example-datastore-id')
 */
async function createSession(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const session = {
      displayName: 'Example Session',
      userPseudoId: 'example-user-pseudo-id',
    };

    const request = {
      parent,
      session,
    };

    const [response] = await client.createSession(request);
    console.log(`Created session: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`State: ${response.state}`);
    console.log(`User Pseudo ID: ${response.userPseudoId}`);
  } catch (err) {
    console.error(
      `error: Failed to create session (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createSession };
// [END discoveryengine_v1_conversationalsearchservice_session_create]