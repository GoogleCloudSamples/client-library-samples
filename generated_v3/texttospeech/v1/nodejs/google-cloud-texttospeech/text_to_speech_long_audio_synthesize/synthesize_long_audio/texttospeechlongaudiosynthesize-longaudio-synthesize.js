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

// [START texttospeech_v1_texttospeechlongaudiosynthesize_synthesize_long_audio]
'use strict';

const {TextToSpeechLongAudioSynthesizeClient} = require('@google-cloud/text-to-speech');
const {status} = require('@grpc/grpc-js');

const client = new TextToSpeechLongAudioSynthesizeClient();

/**
 * Use the synthesizeLongAudio method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The region or location for the synthesis request (for example, 'us-central1').
 * @param {string} outputGcsUri - The Cloud Storage URI where the synthesized audio is written, formatted as 'gs://bucket_name/object_name'.
 */
async function synthesizeLongAudio(projectId, locationId, outputGcsUri) {
  try {
    const voice = {
      languageCode: 'en-US',
      name: 'en-US-Standard-A',
    };
    const audioConfig = {
      audioEncoding: 'LINEAR16',
    };
    const input = {
      text: 'Long audio synthesis enables processing extended text content into speech audio files.',
    };

    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      input,
      audioConfig,
      voice,
      outputGcsUri,
    };

    // Initiate the long-running synthesis operation
    const [operation] = await client.synthesizeLongAudio(request);
    console.log(`Operation name: ${operation.name}`);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log('Synthesis completed successfully.');
    console.log(`Audio output destination: ${outputGcsUri}`);
    return response;
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error('Invalid argument provided in request:', err.message);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error('Permission denied accessing resources:', err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error('Resource not found:', err.message);
    } else {
      console.error('Synthesis operation failed:', err.message);
    }
    throw err;
  }
}

module.exports = { synthesizeLongAudio };
// [END texttospeech_v1_texttospeechlongaudiosynthesize_synthesize_long_audio]