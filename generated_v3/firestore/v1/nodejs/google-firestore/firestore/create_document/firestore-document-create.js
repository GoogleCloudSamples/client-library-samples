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

// [START firestore_v1_firestore_document_create]
'use strict';

const {FirestoreClient} = require('@google-cloud/firestore/build/src/v1');

const client = new FirestoreClient();

/**
 * Creates a document in a Firestore collection.
 *
 * @param {string} collectionId - The collection ID relative to parent under which the document is created (for example, 'chatrooms'). Caller-chosen identifier.
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id'). Caller-chosen identifier.
 * @param {string} databaseId - The Firestore database ID (for example, '(default)'). Caller-chosen or default database identifier.
 * @param {string} documentId - The client-assigned document ID to use for this document. Caller-chosen identifier. Optional; if not specified, Firestore generates an ID automatically.
 */
async function createDocument(collectionId, projectId, databaseId, documentId) {
  const parent = `projects/${projectId}/databases/${databaseId}/documents`;
  const document = {
    fields: {
      title: {
        stringValue: 'Sample Title',
      },
    },
  };

  const request = {
    parent,
    collectionId,
    document,
  };

  if (documentId) {
    request.documentId = documentId;
  }

  try {
    const [response] = await client.createDocument(request);
    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
  } catch (err) {
    console.error(
      `error: createDocument failed for project_id=${projectId} database_id=${databaseId} collection_id=${collectionId} document_id=${documentId || 'auto'}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {createDocument};
// [END firestore_v1_firestore_document_create]