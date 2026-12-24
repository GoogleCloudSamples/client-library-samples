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

// [START firestore_v1beta1_firestore_rollback]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Rolls back an active transaction in a Firestore database.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID, typically '(default)'.
 */
async function rollback(projectId, databaseId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;

    // Begin a transaction to obtain a transaction identifier.
    const [beginTransactionResponse] = await client.beginTransaction({
      database,
    });
    const transaction = beginTransactionResponse.transaction;

    // Roll back the transaction.
    await client.rollback({
      database,
      transaction,
    });

    console.log(`Transaction rolled back successfully for database: ${database}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Rollback request failed for database ${databaseId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1beta1_firestore_rollback]

module.exports = { rollback };