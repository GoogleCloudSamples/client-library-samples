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

// [START speech_v2_speech_batch_recognize]

const {SpeechClient} = require('@google-cloud/speech').v2;
const {status} = require('@grpc/grpc-js');

/**
 * Transcribes audio from Cloud Storage using a Speech recognizer.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the Recognizer and Speech API.
 * @param {string} recognizerId - The identifier of the Recognizer.
 * @param {string} gcsInputUri - The Cloud Storage URI of the input audio file to transcribe.
 */
async function batchRecognize(projectId, locationId, recognizerId, gcsInputUri) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-speech.googleapis.com`;
    }
    const client = new SpeechClient(clientOptions);

    const recognizer = `projects/${projectId}/locations/${locationId}/recognizers/${recognizerId}`;
    const files = [{uri: gcsInputUri}];
    const recognitionOutputConfig = {
      inlineResponseConfig: {},
    };

    const request = {
      recognizer,
      files,
      recognitionOutputConfig,
    };

    const [operation] = await client.batchRecognize(request);
    const [response] = await operation.promise();

    console.log('Operation completed successfully.');
    if (response.results) {
      for (const [uri, fileResult] of Object.entries(response.results)) {
        console.log(`File: ${uri}`);
        const transcript = fileResult.transcript?.results
          ?.map(result => result.alternatives?.[0]?.transcript)
          .filter(Boolean)
          .join('\n');
        if (transcript) {
          console.log(`Transcript: ${transcript}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchRecognize request failed for recognizer ${recognizerId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END speech_v2_speech_batch_recognize]

module.exports = { batchRecognize };