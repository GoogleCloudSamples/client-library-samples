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

// [START discoveryengine_v1alpha_searchservice_search]
'use strict';

const {SearchServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new SearchServiceClient();

/**
 * Performs a search on a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The geographic location of the data store, such as 'global' or a supported multi-region.
 * @param {string} dataStoreId - The unique identifier of the DataStore to search.
 */
async function search(projectId, locationId, dataStoreId) {
  try {
    const servingConfig = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/servingConfigs/default_serving_config`;

    const request = {
      servingConfig,
      query: 'Google',
      pageSize: 10,
    };

    const [response] = await client.search(request, {autoPaginate: false});

    console.log(`Search completed. Retrieved ${response.length} results:`);
    for (const result of response) {
      console.log(`- Result ID: ${result.id}`);
      if (result.document && result.document.derivedStructData) {
        console.log(`  Document metadata: ${JSON.stringify(result.document.derivedStructData)}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Data store or serving config not found (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing resource (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { search };
// [END discoveryengine_v1alpha_searchservice_search]