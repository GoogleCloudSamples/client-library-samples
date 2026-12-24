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

// [START firestore_v1beta1_firestore_document_update]
const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Updates a document using the Firestore API.
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the Firestore database.
 * @param {string} databaseId - The ID of the Firestore database, such as '(default)'.
 * @param {string} collectionId - The ID of the Firestore collection containing the document.
 * @param {string} documentId - The ID of the Firestore document to update.
 */
async function updateDocument(projectId, databaseId, collectionId, documentId) {
  try {
    const document = {
      name: `projects/${projectId}/databases/${databaseId}/documents/${collectionId}/${documentId}`,
      fields: {
        description: {
          stringValue: 'Updated description text',
        },
      },
    };
    const updateMask = {
      fieldPaths: ['description'],
    };

    const request = {
      document,
      updateMask,
    };

    const [response] = await client.updateDocument(request);
    console.log(`Updated document: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the document exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateDocument request failed for document ${documentId} in collection ${collectionId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_document_update]

module.exports = { updateDocument };