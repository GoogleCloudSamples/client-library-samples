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

// [START discoveryengine_v1beta_documentservice_document_get]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a document from a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or multi-region where the service is located (for example, 'global', 'us', 'eu').
 * @param {string} dataStoreId - The ID of the Data Store containing the document.
 * @param {string} branchId - The ID of the Branch under the Data Store.
 * @param {string} documentId - The ID of the Document to retrieve.
 */
async function getDocument(projectId, locationId, dataStoreId, branchId, documentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new DocumentServiceClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}/documents/${documentId}`;

    const request = {
      name,
    };

    const [document] = await client.getDocument(request);

    console.log(`Retrieved document: ${document.name}`);
    console.log(`Document ID: ${document.id}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}, documentId=${documentId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Document not found (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while accessing document (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve document (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getDocument };
// [END discoveryengine_v1beta_documentservice_document_get]