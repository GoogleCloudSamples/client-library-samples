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

// [START retail_v2_conversationalsearchservice_conversational_search]

const {ConversationalSearchServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Use the conversationalSearch method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} visitorId - A unique identifier for tracking visitors (such as an HTTP cookie or session ID) to maintain session context.
 * @param {string} locationId - The Google Cloud location ID (must be 'global' for Retail Search).
 */
async function conversationalSearch(projectId, visitorId, locationId) {
  try {
    const branch = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/0`;
    const placement = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/placements/default_search`;

    const request = {
      placement,
      branch,
      visitorId,
      query: 'running shoes',
    };

    const responseStream = client.conversationalSearch(request);

    for await (const response of responseStream) {
      console.log(`Conversation ID: ${response.conversationId}`);
      if (response.searchResults && response.searchResults.length > 0) {
        for (const result of response.searchResults) {
          console.log(`Product ID: ${result.product?.id}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ConversationalSearch request failed for placement default_search in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_conversationalsearchservice_conversational_search]

module.exports = { conversationalSearch };