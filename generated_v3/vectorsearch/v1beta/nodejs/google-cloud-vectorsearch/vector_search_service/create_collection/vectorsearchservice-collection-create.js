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

// [START vectorsearch_v1beta_vectorsearchservice_collection_create]

const {VectorSearchServiceClient} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new VectorSearchServiceClient();

/**
 * Creates a collection in Vector Search.
 *
 * @param {string} collectionId - The caller-specified ID of the Collection to create. Must be 1-63 characters long, match [a-z](?:[-a-z0-9]{0,61}[a-z0-9])?, and start with a lowercase letter.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 */
async function createCollection(collectionId, projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const embeddingField = {
      denseVector: {
        dimension: 128,
        dimensions: 128,
      },
    };
    const collection = {
      displayName: 'Example Collection',
      description: 'Collection created for vector search demonstration',
      vectorSchema: {
        embedding: embeddingField,
      },
    };

    const [operation] = await client.createCollection({
      parent,
      collectionId,
      collection,
    });
    const [response] = await operation.promise();

    console.log(`Created collection: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the collection ID is unique: ${err.message}`
      );
    } else {
      console.error(
        `Error: createCollection request failed for collection ${collectionId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vectorsearch_v1beta_vectorsearchservice_collection_create]

module.exports = { createCollection };