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

// [START firestore_v1_firestore_commit]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Commits a transaction or batch of writes to the Firestore database.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} databaseId - The ID of the Firestore database, usually '(default)' (for example, 'example-database-id').
 * @param {string} collectionId - The ID of the document collection (for example, 'example-collection-id').
 * @param {string} documentId - The client-assigned ID of the document to write (for example, 'example-document-id').
 */
async function commit(projectId, databaseId, collectionId, documentId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;
    const writes = [
      {
        update: {
          name: `${database}/documents/${collectionId}/${documentId}`,
          fields: {
            name: {
              stringValue: 'example-data',
            },
          },
        },
      },
    ];

    const [response] = await client.commit({
      database,
      writes,
    });

    console.log(`Committed ${response.writeResults?.length ?? 0} write operation(s).`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the database exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Commit failed for document ${documentId} in database ${databaseId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1_firestore_commit]

module.exports = { commit };