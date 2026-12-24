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

// [START vectorsearch_v1_vectorsearchservice_collection_delete]
'use strict';

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient();

/**
 * Deletes a Vector Search collection.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the collection is located.
 * @param {string} collectionId - The caller-chosen identifier of the Collection to delete.
 */
async function deleteCollection(projectId, locationId, collectionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;

    // Initiates the long-running operation to delete the collection
    const [operation] = await client.deleteCollection({name});

    // Waits for the operation to complete
    await operation.promise();

    console.log(`Deleted collection: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Collection not found (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete collection (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCollection };
// [END vectorsearch_v1_vectorsearchservice_collection_delete]