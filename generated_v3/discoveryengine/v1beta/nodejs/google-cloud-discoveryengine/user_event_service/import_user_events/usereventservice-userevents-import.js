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

// [START discoveryengine_v1beta_usereventservice_import_user_events]
'use strict';

const {UserEventServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new UserEventServiceClient();

/**
 * Import user events into a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the data store resides (for example, 'global').
 * @param {string} dataStoreId - The target DataStore ID.
 */
async function importUserEvents(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const inlineSource = {
      userEvents: [
        {
          eventType: 'view-item',
          userPseudoId: 'example-user-pseudo-id',
          eventTime: {
            seconds: Math.floor(Date.now() / 1000),
          },
          documents: [
            {
              id: 'example-document-id',
            },
          ],
        },
      ],
    };

    const request = {
      parent,
      inlineSource,
    };

    // Submits the import operation and waits for completion
    const [operation] = await client.importUserEvents(request);
    const [response] = await operation.promise();

    console.log('Import operation completed.');
    console.log(`Joined events count: ${response.joinedEventsCount || 0}`);
    console.log(`Unjoined events count: ${response.unjoinedEventsCount || 0}`);
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}: ${err.message}`);
    } else if (err.code) {
      console.error(`error: API operation failed with status ${err.code} for project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}: ${err.message}`);
    } else {
      console.error(`error: Unexpected error for project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}:`, err);
    }
    throw err;
  }
}

module.exports = { importUserEvents };
// [END discoveryengine_v1beta_usereventservice_import_user_events]