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

// [START discoveryengine_v1_usereventservice_import_user_events]
'use strict';

const {UserEventServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

/**
 * Import user events inline into a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global')
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 */
async function importUserEvents(projectId, locationId, collectionId, dataStoreId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new UserEventServiceClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;
    const inlineSource = {
      userEvents: [
        {
          eventType: 'search',
          userPseudoId: 'user-1',
          eventTime: {
            seconds: Math.floor(Date.now() / 1000),
            nanos: 0,
          },
          searchInfo: {
            searchQuery: 'example search query',
          },
        },
      ],
    };

    const request = {
      parent,
      inlineSource,
    };

    const [operation] = await client.importUserEvents(request);
    const [response] = await operation.promise();

    console.log(`Operation completed: ${operation.name}`);
    console.log(`Joined events count: ${response.joinedEventsCount || 0}`);
    console.log(`Unjoined events count: ${response.unjoinedEventsCount || 0}`);
  } catch (err) {
    if (err.code && Object.values(status).includes(err.code)) {
      console.error(
        `error: importUserEvents failed for project=${projectId} location=${locationId} collection=${collectionId} dataStore=${dataStoreId} (${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { importUserEvents };
// [END discoveryengine_v1_usereventservice_import_user_events]