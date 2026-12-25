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

// [START retail_v2alpha_usereventservice_write_user_event]

const {UserEventServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new UserEventServiceClient();

/**
 * Writes a user event to the Retail catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the Retail catalog, typically 'global'.
 * @param {string} catalogId - The Retail catalog identifier, usually 'default_catalog'.
 */
async function writeUserEvent(projectId, locationId, catalogId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;
    const userEvent = {
      eventType: 'home-page-view',
      visitorId: 'visitor123',
      uri: 'https://example.com/home',
    };

    const request = {
      parent,
      userEvent,
    };

    const [response] = await client.writeUserEvent(request);
    console.log(`Written user event type: ${response.eventType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the event payload is valid and meets requirements: ${err.message}`
      );
    } else {
      console.error(
        `Error: WriteUserEvent request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_usereventservice_write_user_event]

module.exports = { writeUserEvent };