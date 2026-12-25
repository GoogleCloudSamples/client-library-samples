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

// [START discoveryengine_v1beta_documentservice_document_create]
'use strict';

const {v1beta} = require('@google-cloud/discoveryengine');

/**
 * Creates a document in a Discovery Engine data store branch.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the data store is hosted (for example, 'global').
 * @param {string} dataStoreId - The ID of the data store (for example, 'example-datastore-id').
 * @param {string} branchId - The ID of the branch (for example, 'default_branch' or '0').
 * @param {string} documentId - The caller-specified ID for the document, conforming to RFC-1034 with a maximum length of 128 characters (for example, 'example-document-id').
 */
async function createDocument(projectId, locationId, dataStoreId, branchId, documentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new v1beta.DocumentServiceClient(clientOptions);

  try {
    // Construct the parent branch resource name
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;

    // Instantiate the document message with structured content
    const document = {
      jsonData: JSON.stringify({
        title: 'Example Document',
        content: 'Example document content for indexing.',
      }),
    };

    const request = {
      parent,
      document,
      documentId,
    };

    const [response] = await client.createDocument(request);
    console.log(`Document ID: ${response.id}`);
    console.log(`Document Name: ${response.name}`);
  } catch (err) {
    console.error(
      `error: createDocument failed (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}, documentId=${documentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createDocument };
// [END discoveryengine_v1beta_documentservice_document_create]