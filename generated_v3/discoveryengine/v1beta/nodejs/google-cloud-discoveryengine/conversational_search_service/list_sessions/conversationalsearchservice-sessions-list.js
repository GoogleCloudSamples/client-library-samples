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

// [START discoveryengine_v1beta_conversationalsearchservice_sessions_list]
'use strict';

const {ConversationalSearchServiceClient} =
  require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Lists conversational search sessions for a data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global' or 'us').
 * @param {string} dataStoreId - The ID of the data store (for example, 'example-data-store-id').
 */
async function listSessions(projectId, locationId, dataStoreId) {
  try {
    const apiEndpoint =
      locationId === 'global'
        ? 'discoveryengine.googleapis.com'
        : `${locationId}-discoveryengine.googleapis.com`;

    const client = new ConversationalSearchServiceClient({apiEndpoint});

    const parent = `projects/${projectId}/locations/${locationId}/collections/default_collection/dataStores/${dataStoreId}`;
    const request = {
      parent,
    };

    const [sessions] = await client.listSessions(request);

    console.log(`Found ${sessions.length} sessions.`);
    for (const session of sessions) {
      console.log(`Session Name: ${session.name}`);
      console.log(`State: ${session.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: API error (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {listSessions};
// [END discoveryengine_v1beta_conversationalsearchservice_sessions_list]