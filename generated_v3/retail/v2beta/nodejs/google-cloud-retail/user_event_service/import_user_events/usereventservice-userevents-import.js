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

// [START retail_v2beta_usereventservice_import_user_events]

const {UserEventServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new UserEventServiceClient();

/**
 * Imports user events into a catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Retail API location ID, such as 'global'.
 * @param {string} catalogId - The Retail catalog ID, typically 'default_catalog'.
 */
async function importUserEvents(projectId, locationId, catalogId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const userEvent = {
      eventType: 'home-page-view',
      visitorId: 'example-visitor-1',
      eventTime: {
        seconds: Math.floor(Date.now() / 1000),
        nanos: 0,
      },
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
    console.log(`Operation completed: ${operation.name}`);
    console.log(`Import summary: ${JSON.stringify(response.importSummary)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportUserEvents request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_usereventservice_import_user_events]

module.exports = { importUserEvents };