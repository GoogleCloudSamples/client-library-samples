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

// [START firestore_v1beta1_firestore_run_query]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Executes a query against a Firestore collection using RunQuery.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} databaseId The ID of the Firestore database.
 * @param {string} collectionId The ID of the Firestore collection to query.
 */
async function runQuery(projectId, databaseId, collectionId) {
  try {
    const parent = `projects/${projectId}/databases/${databaseId}/documents`;
    const collectionSelector = {
      collectionId,
    };
    const structuredQuery = {
      from: [collectionSelector],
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
      console.error(
        `Error: Check that the database and collection exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RunQuery failed for collection ${collectionId} in database ${databaseId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_run_query]

module.exports = { runQuery };