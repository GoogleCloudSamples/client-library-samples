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

// [START discoveryengine_v1_documentservice_batch_get_documents_metadata]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine');

/**
 * Retrieves metadata for documents matching specified criteria.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or multi-region for the data store (for example, 'global' or 'us').
 * @param {string} dataStoreId - The ID of the data store.
 * @param {string} branchId - The ID of the branch (for example, 'default_branch' or '0').
 */
async function batchGetDocumentsMetadata(projectId, locationId, dataStoreId, branchId) {
  try {
    const matcher = {
      urisMatcher: {
        uris: ['https://cloud.google.com/'],
      },
    };
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;

    const request = {
      parent,
      matcher,
    };

    // Route requests to the regional endpoint when targeting non-global locations.
    const clientOptions =
      locationId === 'global'
        ? {}
        : {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`};
    const documentClient = new DocumentServiceClient(clientOptions);

    const [response] = await documentClient.batchGetDocumentsMetadata(request);

    console.log('Retrieved documents metadata:');
    if (response.documentsMetadata && response.documentsMetadata.length > 0) {
      for (const metadata of response.documentsMetadata) {
        const matcherVal =
          metadata.matcherValue?.uri ||
          metadata.matcherValue?.fhirResource ||
          '';
        console.log(`Document: ${matcherVal}, State: ${metadata.state}`);
      }
    } else {
      console.log('No documents metadata found for the specified matcher.');
    }
  } catch (err) {
    console.error(
      `error: batchGetDocumentsMetadata failed for project=${projectId} location=${locationId} dataStore=${dataStoreId} branch=${branchId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { batchGetDocumentsMetadata };
// [END discoveryengine_v1_documentservice_batch_get_documents_metadata]