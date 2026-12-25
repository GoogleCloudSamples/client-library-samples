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

// [START discoveryengine_v1_conversationalsearchservice_session_get]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a session from a data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} dataStoreId - The caller-specified ID of the DataStore (for example, 'example-datastore-id').
 * @param {string} sessionId - The server-generated ID of the Session to retrieve (for example, 'example-session-id').
 */
async function getSession(projectId, locationId, dataStoreId, sessionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new ConversationalSearchServiceClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/default_collection/dataStores/${dataStoreId}/sessions/${sessionId}`;

    const request = {
      name,
    };

    const [session] = await client.getSession(request);

    console.log(`Display name: ${session.displayName}`);
    console.log(`Retrieved session: ${session.name}`);
    console.log(`Session state: ${session.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: session not found (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`);
    } else {
      console.error(`error: getSession failed (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, sessionId=${sessionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSession };
// [END discoveryengine_v1_conversationalsearchservice_session_get]