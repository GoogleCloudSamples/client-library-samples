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

// [START discoveryengine_v1alpha_conversationalsearchservice_sessions_list]
'use strict';

const {ConversationalSearchServiceClient} = require('@google-cloud/discoveryengine').v1alpha;

const client = new ConversationalSearchServiceClient();

/**
 * Lists conversational search sessions in a given data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 */
async function listSessions(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const request = {
      parent,
    };

    const [sessions] = await client.listSessions(request);

    for (const session of sessions) {
      console.log(`Session name: ${session.name}`);
      console.log(`Session state: ${session.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list sessions for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listSessions };
// [END discoveryengine_v1alpha_conversationalsearchservice_sessions_list]