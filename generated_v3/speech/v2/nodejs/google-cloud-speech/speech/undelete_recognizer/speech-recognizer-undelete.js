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

// [START speech_v2_speech_undelete_recognizer]

const {SpeechClient} = require('@google-cloud/speech').v2;
const {status} = require('@grpc/grpc-js');

const client = new SpeechClient();

/**
 * Use the undeleteRecognizer method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the Recognizer is located (for example, 'global' or 'us-central1').
 * @param {string} recognizerId - The caller-specified ID of the Recognizer to undelete.
 */
async function undeleteRecognizer(projectId, locationId, recognizerId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/recognizers/${recognizerId}`;

    const [operation] = await client.undeleteRecognizer({
      name,
    });
    const [recognizer] = await operation.promise();

    console.log(`Undeleted recognizer: ${recognizer.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists in a deleted state and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UndeleteRecognizer request failed for recognizer ${recognizerId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END speech_v2_speech_undelete_recognizer]

module.exports = { undeleteRecognizer };