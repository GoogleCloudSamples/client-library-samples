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

// [START firestore_v1beta1_firestore_begin_transaction]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Use the beginTransaction method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID, such as '(default)'.
 */
async function beginTransaction(projectId, databaseId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;
    const options = {
      readWrite: {},
    };

    const request = {
      database,
      options,
    };

    const [response] = await client.beginTransaction(request);
    console.log(`Started transaction: ${response.transaction}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: beginTransaction request failed for database ${databaseId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_begin_transaction]

module.exports = { beginTransaction };