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

// [START discoveryengine_v1_usereventservice_collect_user_event]
'use strict';

const {UserEventServiceClient} = require('@google-cloud/discoveryengine');

const client = new UserEventServiceClient();

/**
 * Collects a user event for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location for the data store (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 */
async function collectUserEvent(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const userEvent = encodeURIComponent(
      JSON.stringify({
        eventType: 'view-home-page',
        userPseudoId: 'example-user-pseudo-id',
      })
    );

    const request = {
      parent,
      userEvent,
    };

    const [response] = await client.collectUserEvent(request);

    console.log('User event collected.');
    if (response.contentType) {
      console.log(`Content type: ${response.contentType}`);
    }
  } catch (err) {
    console.error(
      `error: collectUserEvent failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { collectUserEvent };
// [END discoveryengine_v1_usereventservice_collect_user_event]