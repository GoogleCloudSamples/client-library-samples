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

// [START vectorsearch_v1_vectorsearchservice_collection_get]
'use strict';

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient({fallback: 'rest'});

/**
 * Retrieves details of a Vector Search collection.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region where the collection is located.
 * @param {string} collectionId - ID of the collection to retrieve.
 */
async function getCollection(projectId, locationId, collectionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const [response] = await client.getCollection({name});

    console.log(`Collection Name: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createdAt}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: collection ${collectionId} not found in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied getting collection ${collectionId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to get collection ${collectionId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getCollection};
// [END vectorsearch_v1_vectorsearchservice_collection_get]
