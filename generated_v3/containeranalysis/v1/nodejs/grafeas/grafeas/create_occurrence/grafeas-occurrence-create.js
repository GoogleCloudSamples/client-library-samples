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

// [START containeranalysis_v1_grafeas_occurrence_create]

const {GrafeasClient} = require('@google-cloud/grafeas');
const {status} = require('@grpc/grpc-js');

const client = new GrafeasClient();

/**
 * Creates an occurrence for a container image attestation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} noteId - The identifier of the existing Note to attach to this occurrence.
 */
async function createOccurrence(projectId, noteId) {
  try {
    const parent = `projects/${projectId}`;
    const occurrence = {
      resourceUri: `https://gcr.io/${projectId}/example-image@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef`,
      noteName: `projects/${projectId}/notes/${noteId}`,
      attestation: {
        serializedPayload: Buffer.from('example-attestation-payload'),
        signatures: [
          {
            signature: Buffer.from('example-signature'),
            publicKeyId: 'example-key-id',
          },
        ],
      },
    };

    const [response] = await client.createOccurrence({parent, occurrence});
    console.log(`Created occurrence: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent project and note exist and the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the occurrence does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateOccurrence request failed for note ${noteId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END containeranalysis_v1_grafeas_occurrence_create]

module.exports = {createOccurrence};