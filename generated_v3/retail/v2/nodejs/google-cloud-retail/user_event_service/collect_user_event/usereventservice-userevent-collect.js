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

'use strict';

// [START retail_v2_usereventservice_collect_user_event]

const {UserEventServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new UserEventServiceClient();

/**
 * Collects a user event in the Retail catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (e.g., 'global').
 * @param {string} catalogId - The Retail catalog ID (e.g., 'default_catalog').
 */
async function collectUserEvent(projectId, locationId, catalogId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;
    const userEvent = JSON.stringify({
      eventType: 'home-page-view',
      visitorId: 'example-visitor-id',
    });

    const request = {
      parent,
      userEvent,
    };

    const [response] = await client.collectUserEvent(request);
    console.log(
      `Collected user event. Response content type: ${response.contentType}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the user event payload and parent catalog format are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: CollectUserEvent request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_usereventservice_collect_user_event]

module.exports = { collectUserEvent };