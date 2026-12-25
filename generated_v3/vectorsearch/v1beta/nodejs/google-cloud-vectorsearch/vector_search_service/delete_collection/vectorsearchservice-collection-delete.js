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

// [START vectorsearch_v1beta_vectorsearchservice_collection_delete]
'use strict';

const {v1beta} = require('@google-cloud/vectorsearch');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.VectorSearchServiceClient();

/**
 * Delete a Vector Search collection.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Collection is located.
 * @param {string} collectionId - The ID of the Collection to delete.
 */
async function deleteCollection(projectId, locationId, collectionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;

    const [operation] = await client.deleteCollection({name});
    // DeleteCollection is a long-running operation; wait for completion.
    await operation.promise();

    console.log(`Deleted collection: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: collection not found (project_id=${projectId}, location_id=${locationId}, collection_id=${collectionId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed deleting collection (project_id=${projectId}, location_id=${locationId}, collection_id=${collectionId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete collection (project_id=${projectId}, location_id=${locationId}, collection_id=${collectionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCollection };
// [END vectorsearch_v1beta_vectorsearchservice_collection_delete]