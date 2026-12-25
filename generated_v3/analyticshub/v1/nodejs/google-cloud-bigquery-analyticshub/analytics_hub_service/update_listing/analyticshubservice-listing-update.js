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

// [START analyticshub_v1_analyticshubservice_listing_update]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-analyticshub');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Use the updateListing method
 *
 * @param {string} projectId - The Google Cloud project ID containing the data exchange and listing.
 * @param {string} locationId - The Google Cloud region or location for the data exchange and listing, such as 'us' or 'us-central1'.
 * @param {string} dataExchangeId - The ID of the parent data exchange.
 * @param {string} listingId - The ID of the listing to update.
 */
async function updateListing(projectId, locationId, dataExchangeId, listingId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const listing = {
      name: `projects/${projectId}/locations/${locationId}/dataExchanges/${dataExchangeId}/listings/${listingId}`,
      description: 'Updated listing description',
    };

    const [response] = await client.updateListing({
      updateMask,
      listing,
    });

    console.log(`Updated listing: ${response.name}`);
    console.log(`Listing description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateListing request failed for listing ${listingId} in data exchange ${dataExchangeId}, project ${projectId}, location ${locationId}: ${err.message}`
    );
  }
}

// [END analyticshub_v1_analyticshubservice_listing_update]

module.exports = { updateListing };