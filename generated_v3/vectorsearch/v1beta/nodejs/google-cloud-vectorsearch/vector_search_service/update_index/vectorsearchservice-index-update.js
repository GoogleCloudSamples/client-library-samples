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

// [START vectorsearch_v1beta_vectorsearchservice_index_update]
'use strict';

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch').v1beta;

/**
 * Updates an Index in Vector Search.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region or location ID.
 * @param {string} collectionId - ID of the Collection containing the index.
 * @param {string} indexId - ID of the Index to update.
 */
async function updateIndex(projectId, locationId, collectionId, indexId) {
  const client = new VectorSearchServiceClient();

  try {
    const index = {
      name: `projects/${projectId}/locations/${locationId}/collections/${collectionId}/indexes/${indexId}`,
      displayName: 'example-updated-display-name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [operation] = await client.updateIndex({
      index,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated Index name: ${response.name}`);
    console.log(`Updated Index display name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Create time: ${createDate}`);
    }
    if (response.indexField) {
      console.log(`Index field: ${response.indexField}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to update index ${indexId} in collection ${collectionId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateIndex };
// [END vectorsearch_v1beta_vectorsearchservice_index_update]