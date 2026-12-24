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

// [START analyticshub_v1beta1_analyticshubservice_listing_delete]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-data-exchange');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Use the deleteListing method
 *
 * @param {string} projectId - The Google Cloud project ID containing the data exchange and listing.
 * @param {string} locationId - The Google Cloud location ID where the data exchange and listing reside, such as 'us'.
 * @param {string} dataExchangeId - The caller-chosen identifier of the data exchange containing the listing.
 * @param {string} listingId - The caller-chosen identifier of the listing to delete.
 */
async function deleteListing(projectId, locationId, dataExchangeId, listingId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataExchanges/${dataExchangeId}/listings/${listingId}`;
    const request = {
      name,
    };

    await client.deleteListing(request);
    console.log(`Deleted listing: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: deleteListing failed for listing ${listingId} in data exchange ${dataExchangeId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END analyticshub_v1beta1_analyticshubservice_listing_delete]

module.exports = { deleteListing };