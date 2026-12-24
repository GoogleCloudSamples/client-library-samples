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

// [START firestore_v1_firestore_batch_write]
'use strict';

const {v1} = require('@google-cloud/firestore-api');

const client = new v1.FirestoreClient();

/**
 * Applies batch write operations on a Firestore database.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} databaseId - The Firestore database ID (for example, '(default)' or a named database ID).
 */
async function batchWrite(projectId, databaseId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;

    const documentName = `${database}/documents/example-collection/example-document`;
    const documentFields = {
      name: {
        stringValue: 'example-value',
      },
    };
    const document = {
      name: documentName,
      fields: documentFields,
    };
    const writeOperation = {
      update: document,
      updateMask: {
        fieldPaths: ['name'],
      },
    };
    const writes = [writeOperation];

    const request = {
      database,
      writes,
    };

    // Apply writes non-atomically in a batch
    const [response] = await client.batchWrite(request);

    console.log(`Executed batch write on database: ${database}`);
    if (response.writeResults) {
      for (const [index, writeResult] of response.writeResults.entries()) {
        const updateSeconds = writeResult.updateTime ? writeResult.updateTime.seconds : 'N/A';
        console.log(`Write ${index} completed at: ${updateSeconds}`);
      }
    }
    if (response.status) {
      for (const [index, writeStatus] of response.status.entries()) {
        console.log(`Write ${index} status code: ${writeStatus.code}`);
      }
    }
  } catch (err) {
    console.error(
      `error: batchWrite failed for projectId=${projectId}, databaseId=${databaseId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {batchWrite};
// [END firestore_v1_firestore_batch_write]