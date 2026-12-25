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

// [START vectorsearch_v1beta_vectorsearchservice_collection_update]
'use strict';

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient();

/**
 * Update the display name of a collection.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the collection is located (for example, 'us-central1').
 * @param {string} collectionId - The ID of the collection to update.
 */
async function updateCollection(projectId, locationId, collectionId) {
  try {
    const collection = {
      name: `projects/${projectId}/locations/${locationId}/collections/${collectionId}`,
      displayName: 'Updated Collection Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [operation] = await client.updateCollection({
      collection,
      updateMask,
    });

    // UpdateCollection returns a long-running operation
    const [response] = await operation.promise();

    console.log(`Updated collection: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Collection not found (project=${projectId}, location=${locationId}, collection=${collectionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, collection=${collectionId}): ${err.message}`);
    } else {
      console.error(`error: API error (project=${projectId}, location=${locationId}, collection=${collectionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateCollection };
// [END vectorsearch_v1beta_vectorsearchservice_collection_update]