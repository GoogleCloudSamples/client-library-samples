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

// [START firestore_v1_firestore_run_query]
'use strict';

const {FirestoreClient} = require('@google-cloud/firestore/build/src/v1');
const {status} = require('@grpc/grpc-js');

const client = new FirestoreClient();

/**
 * Executes a structured query against a Firestore database.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - Caller-specified ID of the database, typically '(default)'.
 */
async function runQuery(projectId, databaseId) {
  try {
    const parent = `projects/${projectId}/databases/${databaseId}/documents`;
    const structuredQuery = {
      from: [
        {
          collectionId: 'example-collection',
        },
      ],
      limit: {
        value: 10,
      },
    };

    const request = {
      parent,
      structuredQuery,
    };

    const stream = client.runQuery(request);

    for await (const response of stream) {
      if (response.document) {
        console.log(`Document: ${response.document.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} database=${databaseId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} database=${databaseId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} database=${databaseId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Firestore API error (${err.code}) for project=${projectId} database=${databaseId}: ${err.message}`);
    } else {
      console.error(`error: runQuery failed for project=${projectId} database=${databaseId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { runQuery };
// [END firestore_v1_firestore_run_query]