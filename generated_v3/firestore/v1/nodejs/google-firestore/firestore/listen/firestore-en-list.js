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

// [START firestore_v1_firestore_en_list]

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Starts a bidirectional stream to listen for Firestore document changes.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} databaseId - The Firestore database ID, such as '(default)'.
 */
async function listen(projectId, databaseId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;
    const addTarget = {
      targetId: 1,
      query: {
        parent: `${database}/documents`,
      },
    };

    await new Promise((resolve, reject) => {
      const stream = client.listen({
        otherArgs: {
          headers: {
            'google-cloud-resource-prefix': database,
            'x-goog-request-params': `database=${encodeURIComponent(database)}`,
          },
        },
      });

      stream.on('data', response => {
        if (response.targetChange) {
          console.log(`Target change type: ${response.targetChange.targetChangeType}`);
        }
        if (response.documentChange) {
          console.log(`Document changed: ${response.documentChange.document.name}`);
        }
        // Terminate the stream after receiving the initial response
        stream.end();
        resolve();
      });

      stream.on('error', err => {
        reject(err);
      });

      stream.on('end', () => {
        resolve();
      });

      stream.write({
        database,
        addTarget,
      });
    });
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the database exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the necessary permissions are granted: ${err.message}`
      );
    } else {
      console.error(
        `Error: Listen request failed for database ${databaseId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END firestore_v1_firestore_en_list]

module.exports = {listen};