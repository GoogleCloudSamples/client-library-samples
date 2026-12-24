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

// [START analyticshub_v1beta1_analyticshubservice_listings_list]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-data-exchange');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Lists listings within a specified data exchange.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the data exchange (for example, 'us' or 'us-central1').
 * @param {string} dataExchangeId - The identifier of the parent data exchange.
 */
async function listListings(projectId, locationId, dataExchangeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataExchanges/${dataExchangeId}`;

    const [listings] = await client.listListings({
      parent,
    });

    for (const listing of listings) {
      console.log(`Listing: ${listing.displayName} (${listing.name})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the target resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListListings request failed for data exchange ${dataExchangeId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END analyticshub_v1beta1_analyticshubservice_listings_list]

module.exports = { listListings };