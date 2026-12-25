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

// [START firestore_v1_firestore_documents_list]
'use strict';

const {FirestoreClient} = require('@google-cloud/firestore-api');
const {status} = require('@grpc/grpc-js');

const client = new FirestoreClient();

/**
 * Lists documents in a specified Firestore collection.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} databaseId - The ID of the database (for example, '(default)').
 * @param {string} collectionId - The collection ID relative to parent (for example, 'chatrooms').
 */
async function listDocuments(projectId, databaseId, collectionId) {
  try {
    const parent = `projects/${projectId}/databases/${databaseId}/documents`;
    const request = {
      parent,
      collectionId,
      pageSize: 10,
    };

    const [documents] = await client.listDocuments(request);

    for (const document of documents) {
      console.log(`Document name: ${document.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (projectId=${projectId}, databaseId=${databaseId}, collectionId=${collectionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, databaseId=${databaseId}, collectionId=${collectionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, databaseId=${databaseId}, collectionId=${collectionId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: RPC failed with status ${err.code} (projectId=${projectId}, databaseId=${databaseId}, collectionId=${collectionId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, databaseId=${databaseId}, collectionId=${collectionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listDocuments };
// [END firestore_v1_firestore_documents_list]