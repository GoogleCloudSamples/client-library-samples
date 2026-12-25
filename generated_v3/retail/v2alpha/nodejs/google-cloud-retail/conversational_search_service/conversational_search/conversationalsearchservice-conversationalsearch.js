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

// [START retail_v2alpha_conversationalsearchservice_conversational_search]

const {ConversationalSearchServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ConversationalSearchServiceClient();

/**
 * Use the conversationalSearch method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} visitorId - A unique identifier for tracking visitors (such as an HTTP cookie or UUID) to maintain session continuity.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 */
async function conversationalSearch(projectId, visitorId, locationId) {
  const branch = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/0`;
  const placement = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/placements/default_search`;

  try {
    const request = {
      placement,
      branch,
      visitorId,
      query: 'shoes',
    };

    const res = await client.conversationalSearch(request);
    const response = Array.isArray(res) ? res[0] : res;

    console.log(`Conversation ID: ${response.conversationId}`);
    if (response.searchResults) {
      console.log(`Search results returned: ${response.searchResults.length}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the placement name is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the request parameters and field formats are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: ConversationalSearch request failed for placement ${placement} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_conversationalsearchservice_conversational_search]

module.exports = { conversationalSearch };