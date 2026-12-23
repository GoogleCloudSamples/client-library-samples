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

// [START firestore_v1_firestore_collectionids_list]
'use strict';

const {FirestoreClient} = require('@google-cloud/firestore-api');
const {status} = require('@grpc/grpc-js');

const client = new FirestoreClient();

/**
 * Lists top-level collection IDs in a Firestore database.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} databaseId - The Firestore database ID. Use '(default)' for the default database.
 */
async function listCollectionIds(projectId, databaseId) {
  try {
    // Construct the parent document path to list top-level collections
    const parent = `projects/${projectId}/databases/${databaseId}/documents`;
    const request = {
      parent,
    };

    const [collectionIds] = await client.listCollectionIds(request);
    for (const collectionId of collectionIds) {
      console.log(`Collection ID: ${collectionId}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Database not found for project=${projectId} database=${databaseId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId} database=${databaseId}: ${err.message}`);
    } else {
      console.error(`error: Firestore API error (${err.code || 'UNKNOWN'}) for project=${projectId} database=${databaseId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listCollectionIds };
// [END firestore_v1_firestore_collectionids_list]