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

// [START texttospeech_v1beta1_texttospeechlongaudiosynthesize_synthesize_long_audio]

const {TextToSpeechLongAudioSynthesizeClient} = require('@google-cloud/text-to-speech');
const {status} = require('@grpc/grpc-js');

const client = new TextToSpeechLongAudioSynthesizeClient();

/**
 * Use the synthesizeLongAudio method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} outputGcsUri - The Cloud Storage URI where synthesized audio results will be saved.
 */
async function synthesizeLongAudio(projectId, locationId, outputGcsUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const voice = {
      languageCode: 'en-US',
      name: 'en-US-Standard-A',
    };
    const input = {
      text: 'Hello, this is a sample text for long audio synthesis.',
    };
    const audioConfig = {
      audioEncoding: 'LINEAR16',
    };

    const request = {
      parent,
      input,
      audioConfig,
      voice,
      outputGcsUri,
    };

    const [operation] = await client.synthesizeLongAudio(request);
    const [response] = await operation.promise();

    console.log(`Audio synthesis operation completed successfully for URI: ${outputGcsUri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource and storage bucket exist: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the input text, voice parameters, and output URI are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: SynthesizeLongAudio request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END texttospeech_v1beta1_texttospeechlongaudiosynthesize_synthesize_long_audio]

module.exports = { synthesizeLongAudio };