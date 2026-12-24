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

// [START discoveryengine_v1_conversationalsearchservice_sessions_list]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Use the listSessions method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the DataStore (for example, 'global').
 * @param {string} dataStoreId - The caller-assigned ID of the DataStore.
 */
async function listSessions(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const request = {
      parent,
    };

    const [sessions] = await client.listSessions(request);
    console.log(`Retrieved ${sessions.length} sessions.`);
    for (const session of sessions) {
      console.log(`Session name: ${session.name}`);
      console.log(`Session state: ${session.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: data store not found (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: listSessions failed with status code ${err.code} (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSessions };
// [END discoveryengine_v1_conversationalsearchservice_sessions_list]