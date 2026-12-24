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

// [START vectorsearch_v1_vectorsearchservice_index_get]
'use strict';

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient();

/**
 * Retrieves details of a Vector Search index.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} collectionId - The ID of the parent collection.
 * @param {string} indexId - The ID of the index to retrieve.
 */
async function getIndex(projectId, locationId, collectionId, indexId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/indexes/${indexId}`;
    const request = {
      name,
    };

    const [response] = await client.getIndex(request);
    console.log(`Index name: ${response.name}`);
    if (response.displayName) {
      console.log(`Display name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(`Create time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.distanceMetric !== undefined) {
      console.log(`Distance metric: ${response.distanceMetric}`);
    }
    if (response.indexField) {
      console.log(`Index field: ${response.indexField}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Index not found (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, indexId=${indexId}): ${err.message}`);
    } else {
      console.error(`error: Failed to get index (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, indexId=${indexId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getIndex };
// [END vectorsearch_v1_vectorsearchservice_index_get]