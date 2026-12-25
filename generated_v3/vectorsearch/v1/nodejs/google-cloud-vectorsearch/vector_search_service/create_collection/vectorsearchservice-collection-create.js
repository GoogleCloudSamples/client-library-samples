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

// [START vectorsearch_v1_vectorsearchservice_collection_create]
'use strict';

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient();

/**
 * Creates a collection for vector search.
 *
 * @param {string} collectionId The caller-specified ID of the collection to create.
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud region where the collection is created (for example, 'us-central1').
 */
async function createCollection(collectionId, projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const denseVector = {
      dimensions: 128,
    };
    const vectorSchema = {
      embedding: {
        denseVector,
      },
    };
    const collection = {
      displayName: 'Example Collection',
      description: 'Collection created for demonstration purposes',
      vectorSchema,
    };

    const [operation] = await client.createCollection({
      parent,
      collectionId,
      collection,
    });
    const [response] = await operation.promise();

    console.log(`Collection created: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Collection ${collectionId} already exists in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for collection ${collectionId} in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} for collection ${collectionId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {createCollection};
// [END vectorsearch_v1_vectorsearchservice_collection_create]