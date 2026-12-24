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

// [START firestore_v1_firestore_batch_get_documents]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Retrieves documents in batches from Firestore.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The ID of the Firestore database, typically '(default)'.
 * @param {string} collectionId - The ID of the Firestore collection containing the target documents.
 * @param {string} documentId - The ID of the Firestore document to retrieve.
 */
async function batchGetDocuments(projectId, databaseId, collectionId, documentId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;
    const documents = [
      `projects/${projectId}/databases/${databaseId}/documents/${collectionId}/${documentId}`,
    ];

    const stream = client.batchGetDocuments({
      database,
      documents,
    });

    for await (const response of stream) {
      if (response.found) {
        console.log(`Found document: ${response.found.name}`);
      } else if (response.missing) {
        console.log(`Missing document: ${response.missing}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchGetDocuments request failed for document ${documentId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1_firestore_batch_get_documents]

module.exports = { batchGetDocuments };