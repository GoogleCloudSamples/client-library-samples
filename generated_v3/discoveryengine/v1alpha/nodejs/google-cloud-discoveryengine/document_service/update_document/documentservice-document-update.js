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

// [START discoveryengine_v1alpha_documentservice_document_update]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

/**
 * Updates an existing document in a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, such as 'global', 'us', or 'eu'.
 * @param {string} dataStoreId - The ID of the data store.
 * @param {string} branchId - The ID of the branch, such as 'default_branch' or '0'.
 * @param {string} documentId - The ID of the document to update.
 */
async function updateDocument(projectId, locationId, dataStoreId, branchId, documentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new DocumentServiceClient(clientOptions);

  try {
    const document = {
      name: `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}/documents/${documentId}`,
      structData: {
        fields: {
          title: {
            stringValue: 'Updated Example Document',
          },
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
    console.log(`Document ID: ${response.id}`);
    console.log(`Document Name: ${response.name}`);
    console.log(`Struct Data: ${JSON.stringify(response.structData)}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}, documentId=${documentId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Document not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to update document (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDocument };
// [END discoveryengine_v1alpha_documentservice_document_update]