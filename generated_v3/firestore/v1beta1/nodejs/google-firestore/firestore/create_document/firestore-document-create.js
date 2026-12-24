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

// [START firestore_v1beta1_firestore_document_create]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Creates a document in a Firestore collection.
 *
 * @param {string} collectionId - The collection ID under which the document is created.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID.
 */
async function createDocument(collectionId, projectId, databaseId) {
  try {
    const parent = `projects/${projectId}/databases/${databaseId}/documents`;
    const titleValue = {
      stringValue: 'Sample Document',
    };
    const document = {
      fields: {
        title: titleValue,
      },
    };

    const request = {
      parent,
      collectionId,
      document,
    };

    const [response] = await client.createDocument(request);
    console.log(`Created document: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the document does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: createDocument request failed for collection ${collectionId} in database ${databaseId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_document_create]

module.exports = { createDocument };