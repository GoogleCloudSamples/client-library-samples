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

// [START firestore_v1beta1_firestore_document_delete]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Deletes a document from a Firestore database.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID. Use '(default)' for the default database.
 * @param {string} documentPathId - The relative resource path of the document to delete, formatted as slash-separated collection and document IDs (for example, 'cities/LA').
 */
async function deleteDocument(projectId, databaseId, documentPathId) {
  try {
    const name = `projects/${projectId}/databases/${databaseId}/documents/${documentPathId}`;
    const request = {
      name,
    };

    await client.deleteDocument(request);
    console.log(`Deleted document: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteDocument request failed for document ${documentPathId} in database ${databaseId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_document_delete]

module.exports = { deleteDocument };