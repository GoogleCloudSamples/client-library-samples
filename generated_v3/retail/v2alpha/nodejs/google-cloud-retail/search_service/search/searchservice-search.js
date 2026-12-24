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

// [START retail_v2alpha_searchservice_search]

const {SearchServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new SearchServiceClient();

/**
 * Searches products using the Retail SearchService.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} visitorId - A unique identifier for tracking visitors (such as an end-user session or cookie ID).
 * @param {string} locationId - The Google Cloud location ID (must be 'global').
 */
async function search(projectId, visitorId, locationId) {
  const placement = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/servingConfigs/default_serving_config`;

  try {
    const request = {
      placement,
      visitorId,
      query: 'Apparel',
      pageSize: 10,
    };

    const [results] = await client.search(request);
    console.log(`Found ${results.length} search results:`);
    for (const result of results) {
      console.log(`Product ID: ${result.id}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog and serving config exist and the placement ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the visitor ID and query parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: Search request failed for serving config ${placement} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_searchservice_search]

module.exports = { search };