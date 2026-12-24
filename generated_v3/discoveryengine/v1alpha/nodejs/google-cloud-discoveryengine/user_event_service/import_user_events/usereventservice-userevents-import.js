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

// [START discoveryengine_v1alpha_usereventservice_import_user_events]
'use strict';

const {v1alpha} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha.UserEventServiceClient();

/**
 * Imports user events into a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} dataStoreId - The ID of the target DataStore.
 */
async function importUserEvents(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const inlineSource = {
      userEvents: [
        {
          eventType: 'view-home-page',
          userPseudoId: 'example-user-pseudo-id',
          eventTime: {
            seconds: Math.floor(Date.now() / 1000),
            nanos: 0,
          },
        },
      ],
    };

    const request = {
      parent,
      inlineSource,
    };

    // Initialize the import operation
    const [operation] = await client.importUserEvents(request);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log(`Joined Events Count: ${response.joinedEventsCount || 0}`);
    console.log(`Unjoined Events Count: ${response.unjoinedEventsCount || 0}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Target DataStore not found for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for user events import for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for user events import for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`);
    } else {
      console.error(`error: Import user events failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { importUserEvents };
// [END discoveryengine_v1alpha_usereventservice_import_user_events]