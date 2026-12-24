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

// [START analyticshub_v1_analyticshubservice_listings_list]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-analyticshub');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Use the listListings method
 *
 * @param {string} projectId - The Google Cloud project ID containing the data exchange.
 * @param {string} locationId - The Google Cloud location or region of the data exchange.
 * @param {string} dataExchangeId - The identifier of the pre-existing data exchange whose listings are being listed.
 */
async function listListings(projectId, locationId, dataExchangeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataExchanges/${dataExchangeId}`;

    const request = {
      parent,
    };

    const [listings] = await client.listListings(request);
    for (const listing of listings) {
      console.log(`Listing: ${listing.displayName} (${listing.name})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the data exchange exists and the identifier is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: listListings request failed for data exchange ${dataExchangeId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END analyticshub_v1_analyticshubservice_listings_list]

module.exports = { listListings };