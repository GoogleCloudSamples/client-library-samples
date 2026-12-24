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

// [START discoveryengine_v1_searchservice_search]
'use strict';

const {SearchServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new SearchServiceClient();

/**
 * Searches a Discovery Engine data store for matching documents.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The geographic location of the data store (for example, 'global' or 'us').
 * @param {string} dataStoreId - The unique identifier of the DataStore to search (for example, 'example-data-store').
 * @param {string} query - The raw search query text (for example, 'Google Cloud').
 */
async function search(projectId, locationId, dataStoreId, query) {
  try {
    const servingConfig = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/servingConfigs/default_serving_config`;

    const searchClient =
      locationId === 'global'
        ? client
        : new SearchServiceClient({
            apiEndpoint: `${locationId}-discoveryengine.googleapis.com`,
          });

    const request = {
      servingConfig,
      query,
      pageSize: 10,
    };

    const [response] = await searchClient.search(request, {autoPaginate: false});

    console.log(`Retrieved ${response.length} search results.`);
    for (const result of response) {
      console.log(`Document ID: ${result.id}`);
      if (result.document && result.document.derivedStructData) {
        const title = result.document.derivedStructData.title;
        if (title) {
          console.log(`Document Title: ${title}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} dataStore=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} dataStore=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} dataStore=${dataStoreId}: ${err.message}`);
    } else {
      console.error(`error: search failed for project=${projectId} location=${locationId} dataStore=${dataStoreId} (code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { search };
// [END discoveryengine_v1_searchservice_search]