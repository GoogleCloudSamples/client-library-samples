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

// [START discoveryengine_v1beta_documentservice_document_update]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new DocumentServiceClient();

/**
 * Updates a document in a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, typically 'global'.
 * @param {string} dataStoreId - The ID of the Discovery Engine data store.
 * @param {string} branchId - The ID of the branch, typically 'default_branch' or '0'.
 * @param {string} documentId - The ID of the document to update.
 */
async function updateDocument(projectId, locationId, dataStoreId, branchId, documentId) {
  try {
    const document = {
      name: `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}/documents/${documentId}`,
      structData: {
        fields: {
          title: {stringValue: 'Example Updated Title'},
        },
      },
    };
    const updateMask = {
      paths: ['struct_data'],
    };

    const request = {
      document,
      updateMask,
    };

    const [response] = await client.updateDocument(request);
    console.log(`Document updated: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to update document (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}, documentId=${documentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateDocument };
// [END discoveryengine_v1beta_documentservice_document_update]