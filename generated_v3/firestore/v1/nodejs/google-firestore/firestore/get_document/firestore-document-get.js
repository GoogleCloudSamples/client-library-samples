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

// [START firestore_v1_firestore_document_get]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Retrieves a Firestore document using the Firestore API.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID, such as '(default)'.
 * @param {string} documentPath - The relative slash-separated path of the document within the database.
 */
async function getDocument(projectId, databaseId, documentPath) {
  try {
    const name = `projects/${projectId}/databases/${databaseId}/documents/${documentPath}`;
    const request = {
      name,
    };

    const [document] = await client.getDocument(request);

    console.log(`Retrieved document: ${document.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the document exists and the document path is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Failed to retrieve document ${documentPath} in database ${databaseId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1_firestore_document_get]

module.exports = { getDocument };