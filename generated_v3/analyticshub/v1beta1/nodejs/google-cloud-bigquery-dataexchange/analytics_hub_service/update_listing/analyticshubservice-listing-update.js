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

// [START analyticshub_v1beta1_analyticshubservice_listing_update]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-data-exchange');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Use the updateListing method
 *
 * @param {string} projectId - The Google Cloud project ID containing the data exchange and listing.
 * @param {string} locationId - The Google Cloud region or location of the data exchange and listing (for example, 'us' or 'us-central1').
 * @param {string} dataExchangeId - The identifier of the existing data exchange containing the listing.
 * @param {string} listingId - The identifier of the listing to update.
 */
async function updateListing(projectId, locationId, dataExchangeId, listingId) {
  try {
    const listing = {
      name: `projects/${projectId}/locations/${locationId}/dataExchanges/${dataExchangeId}/listings/${listingId}`,
      description: 'Updated description for the data listing.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateListing({
      listing,
      updateMask,
    });

    console.log(`Updated listing: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the data exchange and listing exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateListing request failed for listing ${listingId} in data exchange ${dataExchangeId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END analyticshub_v1beta1_analyticshubservice_listing_update]

module.exports = { updateListing };