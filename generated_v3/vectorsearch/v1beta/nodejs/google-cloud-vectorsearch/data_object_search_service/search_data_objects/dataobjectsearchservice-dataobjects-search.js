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

// [START vectorsearch_v1beta_dataobjectsearchservice_dataobjects_search]

const {DataObjectSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new DataObjectSearchServiceClient();

/**
 * Use the searchDataObjects method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} collectionId - The caller-chosen ID of the collection to search.
 */
async function searchDataObjects(projectId, locationId, collectionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const vectorSearch = {
      searchField: 'embedding',
      vector: {
        values: [0.1, 0.2, 0.3, 0.4],
      },
    };

    const request = {
      parent,
      vectorSearch,
    };

    const [response] = await client.searchDataObjects(request);

    console.log(`Search completed successfully for collection: ${collectionId}`);
    if (response.results && response.results.length > 0) {
      console.log(`Found ${response.results.length} matching data objects:`);
      for (const result of response.results) {
        console.log(`- Data object: ${result.dataObject?.name || 'result'}`);
      }
    } else {
      console.log('No data objects matched the search query.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the collection exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SearchDataObjects request failed for collection ${collectionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1beta_dataobjectsearchservice_dataobjects_search]

module.exports = { searchDataObjects };