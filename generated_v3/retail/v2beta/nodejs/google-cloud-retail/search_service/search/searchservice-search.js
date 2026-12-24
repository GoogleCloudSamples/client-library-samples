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

// [START retail_v2beta_searchservice_search]

const {SearchServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new SearchServiceClient();

/**
 * Searches the catalog for products matching a query.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} visitorId - A unique identifier for tracking visitors, such as an HTTP cookie or session ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 */
async function search(projectId, visitorId, locationId) {
  try {
    const placement = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/servingConfigs/default_serving_config`;

    const request = {
      placement,
      query: 'shoes',
      visitorId,
      pageSize: 10,
    };

    const [results] = await client.search(request);
    console.log(`Found ${results.length} products:`);
    for (const result of results) {
      console.log(`- Product ID: ${result.id}, Title: ${result.product?.title}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog and serving config exist and the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the search parameters and placement format are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: Search request failed for serving config default_serving_config in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_searchservice_search]

module.exports = { search };