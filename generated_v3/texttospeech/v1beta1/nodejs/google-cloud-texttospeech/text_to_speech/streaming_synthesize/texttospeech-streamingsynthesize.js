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

// [START texttospeech_v1beta1_texttospeech_streaming_synthesize]

const {TextToSpeechClient} = require('@google-cloud/text-to-speech');
const {status} = require('@grpc/grpc-js');

const client = new TextToSpeechClient();

/**
 * Synthesizes speech from text using bidirectional streaming.
 */
async function streamingSynthesize() {
  try {
    const streamingConfig = {
      voice: {
        languageCode: 'en-US',
        name: 'en-US-Journey-F',
      },
      streamingAudioConfig: {
        audioEncoding: 'OGG_OPUS',
      },
    };

    const input = {
      text: 'Hello! This is a streaming text-to-speech demonstration.',
    };

    await new Promise((resolve, reject) => {
      const stream = client.streamingSynthesize();
      let totalAudioBytes = 0;

      stream.on('data', response => {
        if (response.audioContent && response.audioContent.length > 0) {
          totalAudioBytes += response.audioContent.length;
          console.log(
            `Received audio chunk: ${response.audioContent.length} bytes.`
          );
        }
      });

      stream.on('error', reject);
      stream.on('end', () => {
        console.log(
          `Streaming synthesis completed. Total audio bytes received: ${totalAudioBytes}.`
        );
        resolve();
      });

      // Send the initial configuration before sending any text input.
      stream.write({streamingConfig});

      // Send the text content to synthesize.
      stream.write({input});

      // Signal completion of request transmissions.
      stream.end();
    });
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the voice parameters and audio encoding are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: StreamingSynthesize request failed: ${err.message}`
      );
    }
  }
}

// [END texttospeech_v1beta1_texttospeech_streaming_synthesize]

module.exports = { streamingSynthesize };