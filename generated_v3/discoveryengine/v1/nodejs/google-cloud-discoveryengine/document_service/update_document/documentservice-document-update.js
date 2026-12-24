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

// [START discoveryengine_v1_documentservice_document_update]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine');

const client = new DocumentServiceClient();

/**
 * Updates an existing document in a data store branch.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID (for example, 'global', 'us', or 'eu').
 * @param {string} dataStoreId - The Discovery Engine data store ID.
 * @param {string} branchId - The branch ID, typically 'default_branch' or '0'.
 * @param {string} documentId - The ID of the document to update.
 */
async function updateDocument(projectId, locationId, dataStoreId, branchId, documentId) {
  try {
    const documentName = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}/documents/${documentId}`;

    const document = {
      name: documentName,
      id: documentId,
      structData: {
        fields: {
          title: {
            stringValue: 'Updated Document Title',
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
  } catch (err) {
    console.error(
      `error: failed to update document (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}, documentId=${documentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateDocument };
// [END discoveryengine_v1_documentservice_document_update]