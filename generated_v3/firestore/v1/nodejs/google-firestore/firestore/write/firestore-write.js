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

// [START firestore_v1_firestore_write]
'use strict';

const {v1} = require('@google-cloud/firestore');
const {status} = require('@grpc/grpc-js');

const client = new v1.FirestoreClient();

/**
 * Writes documents to a Firestore database using a bidirectional stream.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} databaseId - ID of the Firestore database, for example '(default)' or a caller-chosen custom database ID.
 */
async function write(projectId, databaseId) {
  try {
    const database = `projects/${projectId}/databases/${databaseId}`;
    const documentPath = `${database}/documents/example-collection/example-document`;

    const documentFields = {
      title: {stringValue: 'Example Document'},
      active: {booleanValue: true},
    };

    const writeOperation = {
      update: {
        name: documentPath,
        fields: documentFields,
      },
    };

    // Establish a bidirectional stream to send write operations
    await new Promise((resolve, reject) => {
      const stream = client.write({
        otherArgs: {
          headers: {
            'google-cloud-resource-prefix': database,
            'x-goog-request-params': `database=${database}`,
          },
        },
      });

      let initialized = false;

      stream.on('data', response => {
        if (!initialized) {
          initialized = true;
          stream.write({
            streamId: response.streamId,
            streamToken: response.streamToken,
            writes: [writeOperation],
          });
          stream.end();
          return;
        }

        if (response.commitTime) {
          console.log(`Commit time: ${JSON.stringify(response.commitTime)}`);
        }
        if (response.writeResults) {
          for (const result of response.writeResults) {
            console.log(`Update time: ${JSON.stringify(result.updateTime)}`);
          }
        }
      });

      stream.on('error', err => {
        reject(err);
      });

      stream.on('end', () => {
        resolve();
      });

      // Initialize the stream with the target database before sending write operations
      stream.write({database});
    });
  } catch (err) {
    if (
      err.code === status.INVALID_ARGUMENT ||
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED ||
      err.code === status.ALREADY_EXISTS
    ) {
      console.error(
        `error: failed to write to Firestore database "${databaseId}" in project "${projectId}": ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { write };
// [END firestore_v1_firestore_write]