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

// [START retail_v2beta_conversationalsearchservice_conversational_search]

const {ConversationalSearchServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Executes a conversational search request and processes the streamed results.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} visitorId - A unique identifier for tracking visitors.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 */
async function conversationalSearch(projectId, visitorId, locationId) {
  const placement = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/placements/default_search`;
  const branch = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/0`;

  try {
    const request = {
      placement,
      branch,
      visitorId,
      query: 'Google shoes',
    };

    const stream = client.conversationalSearch(request);
    for await (const response of stream) {
      if (response.conversationId) {
        console.log(`Conversation ID: ${response.conversationId}`);
      }
      const results = response.searchResults || [];
      for (const result of results) {
        const productId = result.product ? result.product.id : 'N/A';
        console.log(`Product ID: ${productId}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ConversationalSearch request failed for placement ${placement} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_conversationalsearchservice_conversational_search]

module.exports = {conversationalSearch};