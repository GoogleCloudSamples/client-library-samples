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

// [START discoveryengine_v1_completionservice_complete_query]
'use strict';

const {CompletionServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new CompletionServiceClient();

/**
 * Completes a query prefix with keyword suggestions for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location or region for the data store (for example, 'global').
 * @param {string} dataStoreId - The unique identifier of the DataStore to query.
 * @param {string} query - The typeahead input used to fetch suggestions (maximum length 128 characters).
 */
async function completeQuery(projectId, locationId, dataStoreId, query) {
  try {
    const dataStore = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const request = {
      dataStore,
      query,
    };

    const [response] = await client.completeQuery(request);

    if (response.querySuggestions && response.querySuggestions.length > 0) {
      for (const item of response.querySuggestions) {
        console.log(`Suggestion: ${item.suggestion}`);
      }
    } else {
      console.log('No suggestions found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Resource not found for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`
      );
    } else {
      console.error(
        `error: CompleteQuery failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { completeQuery };
// [END discoveryengine_v1_completionservice_complete_query]