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

// [START firestore_v1_firestore_document_update]
'use strict';

const {FirestoreClient} = require('@google-cloud/firestore-api');

const client = new FirestoreClient();

/**
 * Updates a Firestore document using the v1 FirestoreClient.
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the Firestore database.
 * @param {string} databaseId - The ID of the Firestore database. Use '(default)' for the default database.
 * @param {string} documentPath - The relative resource path of the document, starting with the collection ID (for example, 'cities/SF').
 */
async function updateDocument(projectId, databaseId, documentPath) {
  try {
    // Construct the document resource to update.
    const document = {
      name: `projects/${projectId}/databases/${databaseId}/documents/${documentPath}`,
      fields: {
        description: {
          stringValue: 'Updated description',
        },
      },
    };

    // Restrict the update operation to the specified fields.
    const updateMask = {
      fieldPaths: ['description'],
    };

    const request = {
      document,
      updateMask,
    };

    const [response] = await client.updateDocument(request);
    console.log(`Resource ID: ${response.name}`);
    if (response.createTime) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.updateTime) {
      console.log(`Update Time: ${new Date(Number(response.updateTime.seconds) * 1000).toISOString()}`);
    }
  } catch (err) {
    console.error(
      `error: failed to update document '${documentPath}' in database '${databaseId}' of project '${projectId}' (code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateDocument };
// [END firestore_v1_firestore_document_update]