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

// [START analyticshub_v1beta1_analyticshubservice_listing_get]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-data-exchange');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Use the getListing method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'US').
 * @param {string} dataExchangeId - The caller-chosen ID of the data exchange containing the listing.
 * @param {string} listingId - The caller-chosen ID of the listing to retrieve.
 */
async function getListing(projectId, locationId, dataExchangeId, listingId) {
  try {
    const name = client.listingPath(
      projectId,
      locationId,
      dataExchangeId,
      listingId
    );

    const [listing] = await client.getListing({name});

    console.log(`Listing name: ${listing.name}`);
    console.log(`Display name: ${listing.displayName}`);
    console.log(`Listing state: ${listing.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the listing exists and the identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetListing request failed for listing ${listingId} in data exchange ${dataExchangeId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END analyticshub_v1beta1_analyticshubservice_listing_get]

module.exports = { getListing };