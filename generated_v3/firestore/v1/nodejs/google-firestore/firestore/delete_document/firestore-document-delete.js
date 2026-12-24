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

// [START firestore_v1_firestore_document_delete]
'use strict';

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Deletes a Firestore document.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID. Use '(default)' for the default database.
 * @param {string} documentPathId - The relative path of the document to delete (for example, 'cities/SF' or 'chatrooms/roomA/messages/msg1').
 */
async function deleteDocument(projectId, databaseId, documentPathId) {
  const name = `projects/${projectId}/databases/${databaseId}/documents/${documentPathId}`;
  try {
    const request = {
      name,
    };

    await client.deleteDocument(request);
    console.log(`Deleted document: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: document '${name}' not found (project=${projectId}, database=${databaseId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for document '${name}' (project=${projectId}, database=${databaseId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete document '${name}' (project=${projectId}, database=${databaseId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteDocument };
// [END firestore_v1_firestore_document_delete]