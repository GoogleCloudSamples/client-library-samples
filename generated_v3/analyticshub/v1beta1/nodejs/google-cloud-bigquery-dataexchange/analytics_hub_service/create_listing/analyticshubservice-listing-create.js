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

// [START analyticshub_v1beta1_analyticshubservice_listing_create]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-data-exchange');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Creates a listing within a data exchange.
 *
 * @param {string} listingId - The caller-chosen identifier for the listing to create.
 * @param {string} projectId - The Google Cloud project ID hosting the data exchange and source dataset.
 * @param {string} locationId - The geographic location or region.
 * @param {string} dataExchangeId - The ID of the existing data exchange.
 * @param {string} datasetId - The ID of the existing BigQuery dataset to share.
 */
async function createListing(listingId, projectId, locationId, dataExchangeId, datasetId) {
  try {
    const parent = client.dataExchangePath(projectId, locationId, dataExchangeId);
    const listing = {
      displayName: 'example-listing',
      bigqueryDataset: {
        dataset: `projects/${projectId}/datasets/${datasetId}`,
      },
    };

    const request = {
      parent,
      listingId,
      listing,
    };

    const [response] = await client.createListing(request);
    console.log(`Created listing: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Provide a unique listing ID: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the data exchange and dataset exist: ${err.message}`);
    } else {
      console.error(
        `Error: CreateListing failed for listing ${listingId} in data exchange ${dataExchangeId} at location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END analyticshub_v1beta1_analyticshubservice_listing_create]

module.exports = { createListing };