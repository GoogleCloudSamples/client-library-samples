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

// [START firestore_v1beta1_firestore_documents_list]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Lists documents in a specified collection.
 *
 * @param {string} collectionId - The ID of the collection to list, relative to the parent.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID, typically '(default)'.
 */
async function listDocuments(collectionId, projectId, databaseId) {
  try {
    const parent = `projects/${projectId}/databases/${databaseId}/documents`;
    const request = {
      parent,
      collectionId,
    };

    const [documents] = await client.listDocuments(request);

    for (const document of documents) {
      console.log(`Document: ${document.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the database ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDocuments request failed for collection ${collectionId} in database ${databaseId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_documents_list]

module.exports = { listDocuments };