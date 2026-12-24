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

// [START discoveryengine_v1beta_documentservice_batch_get_documents_metadata]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves metadata for documents in a data store branch.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} dataStoreId - The ID of the DataStore (for example, 'example-datastore-id').
 * @param {string} branchId - The Branch ID, typically 'default_branch' or '0'.
 */
async function batchGetDocumentsMetadata(projectId, locationId, dataStoreId, branchId) {
  const client = new DocumentServiceClient({
    apiEndpoint:
      locationId === 'global'
        ? 'discoveryengine.googleapis.com'
        : `${locationId}-discoveryengine.googleapis.com`,
  });

  try {
    const matcher = {
      urisMatcher: {
        uris: ['https://example.com/page1'],
      },
    };
    // Include default_collection in the parent branch resource path to match Discovery Engine hierarchy
    const parent = `projects/${projectId}/locations/${locationId}/collections/default_collection/dataStores/${dataStoreId}/branches/${branchId}`;

    const [response] = await client.batchGetDocumentsMetadata({
      parent,
      matcher,
    });

    console.log('Retrieved document metadata:');
    for (const metadata of response.documentsMetadata || []) {
      console.log(JSON.stringify(metadata, null, 2));
    }

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found: ${err.message}`);
      throw err;
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
      throw err;
    } else if (err.code !== undefined) {
      console.error(`Google API error (${err.code}): ${err.message}`);
      throw err;
    } else {
      throw err;
    }
  }
}

module.exports = { batchGetDocumentsMetadata };
// [END discoveryengine_v1beta_documentservice_batch_get_documents_metadata]