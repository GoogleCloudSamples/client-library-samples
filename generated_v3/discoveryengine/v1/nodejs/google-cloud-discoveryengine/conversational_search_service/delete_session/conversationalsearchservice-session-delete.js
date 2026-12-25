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

// [START discoveryengine_v1_conversationalsearchservice_session_delete]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Delete a Discovery Engine session.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 * @param {string} sessionId - ID of the Session (for example, 'example-session-id')
 */
async function deleteSession(projectId, locationId, dataStoreId, sessionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/sessions/${sessionId}`;

    const request = {
      name,
    };

    await client.deleteSession(request);
    console.log(`Deleted session: ${name}`);
  } catch (err) {
    const context = `projectId=${projectId} locationId=${locationId} dataStoreId=${dataStoreId} sessionId=${sessionId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: session not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (${context}): ${err.message}`);
    } else {
      console.error(`error: failed to delete session (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSession };
// [END discoveryengine_v1_conversationalsearchservice_session_delete]