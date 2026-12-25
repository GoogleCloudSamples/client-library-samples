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

// [START discoveryengine_v1alpha_documentservice_batch_get_documents_metadata]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine').v1alpha;

const client = new DocumentServiceClient();

/**
 * Retrieves metadata for documents matching the specified criteria.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the service is hosted (for example, 'global').
 * @param {string} dataStoreId - The caller-specified ID of the DataStore (for example, 'example-datastore-id').
 * @param {string} branchId - The ID of the Branch (typically 'default_branch' or '0').
 */
async function batchGetDocumentsMetadata(projectId, locationId, dataStoreId, branchId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;
    const matcher = {
      urisMatcher: {
        uris: ['https://example.com/page1'],
      },
    };

    const request = {
      parent,
      matcher,
    };

    const [response] = await client.batchGetDocumentsMetadata(request);

    const docs = response.documentsMetadata || [];
    console.log(`Retrieved metadata for ${docs.length} documents.`);
    for (const doc of docs) {
      const uri = doc.matcherValue?.uri ?? 'unknown';
      const state = doc.state ?? 'STATE_UNSPECIFIED';
      console.log(`Document URI: ${uri}, State: ${state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to batch get documents metadata (project_id=${projectId}, location=${locationId}, data_store_id=${dataStoreId}, branch_id=${branchId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { batchGetDocumentsMetadata };
// [END discoveryengine_v1alpha_documentservice_batch_get_documents_metadata]