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

// [START retail_v2alpha_usereventservice_import_user_events]

const {UserEventServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new UserEventServiceClient();

/**
 * Use the importUserEvents method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} catalogId - The Retail catalog ID.
 */
async function importUserEvents(projectId, locationId, catalogId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const currentSeconds = Math.floor(Date.now() / 1000);
    const userEvent = {
      eventType: 'home-page-view',
      visitorId: 'visitor-1',
      eventTime: {seconds: currentSeconds, nanos: 0},
    };

    const inputConfig = {
      userEventInlineSource: {
        userEvents: [userEvent],
      },
    };

    const [operation] = await client.importUserEvents({
      parent,
      inputConfig,
    });

    const [response] = await operation.promise();
    console.log('User events imported successfully.');
    if (response.importSummary) {
      console.log(`Joined events count: ${response.importSummary.joinedEventsCount || 0}`);
      console.log(`Unjoined events count: ${response.importSummary.unjoinedEventsCount || 0}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the parent resource identifier is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the user event payload and timestamp formatting are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportUserEvents operation failed for catalog ${catalogId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_usereventservice_import_user_events]

module.exports = { importUserEvents };