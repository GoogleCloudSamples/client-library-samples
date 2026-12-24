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

// [START retail_v2_searchservice_search]

const {SearchServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new SearchServiceClient();

/**
 * Use the search method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} visitorId - A unique identifier for tracking visitors (for example, an HTTP cookie or session ID).
 * @param {string} locationId - The Google Cloud location ID (must be 'global').
 */
async function search(projectId, visitorId, locationId) {
  try {
    const placement = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/servingConfigs/default_serving_config`;
    const query = 'shoes';

    const request = {
      placement,
      query,
      visitorId,
      pageSize: 10,
    };

    // The client auto-paginates and resolves to an array of matching search results.
    const [response] = await client.search(request);

    console.log(`Search completed. Found ${response.length} results:`);
    for (const result of response) {
      console.log(`- Product ID: ${result.id}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the serving configuration exists and the placement path is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the search parameters and formatting are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: Search request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_searchservice_search]

module.exports = { search };