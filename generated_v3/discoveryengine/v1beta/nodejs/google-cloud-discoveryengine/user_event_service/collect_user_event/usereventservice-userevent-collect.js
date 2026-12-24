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

// [START discoveryengine_v1beta_usereventservice_collect_user_event]
'use strict';

const {UserEventServiceClient} = require('@google-cloud/discoveryengine');

/**
 * Collects a user event for a Discovery Engine DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global' or 'us').
 * @param {string} dataStoreId - The ID of the Discovery Engine DataStore.
 */
async function collectUserEvent(projectId, locationId, dataStoreId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new UserEventServiceClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const userEventData = {
      eventType: 'view-item',
      userPseudoId: 'example-user-pseudo-id',
      eventTime: new Date().toISOString(),
      documents: [
        {
          id: 'example-document-id',
        },
      ],
    };

    // The collectUserEvent endpoint expects a URL-encoded JSON string representation of the user event.
    const userEvent = encodeURIComponent(JSON.stringify(userEventData));

    const request = {
      parent,
      userEvent,
    };

    const [response] = await client.collectUserEvent(request);
    console.log(`Collected user event for DataStore: ${dataStoreId}`);
    if (response && response.contentType) {
      console.log(`Content type: ${response.contentType}`);
    }
  } catch (err) {
    console.error(
      `error: collectUserEvent failed (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { collectUserEvent };
// [END discoveryengine_v1beta_usereventservice_collect_user_event]