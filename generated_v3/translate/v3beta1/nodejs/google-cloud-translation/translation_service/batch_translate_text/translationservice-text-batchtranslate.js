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

// [START translate_v3beta1_translationservice_batch_translate_text]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');

const client = new TranslationServiceClient();

/**
 * Translates a batch of text files from a Cloud Storage bucket and writes the output to Cloud Storage.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the batch translation request is processed (for example, 'us-central1').
 * @param {string} bucketName - The Cloud Storage bucket name containing the input file and receiving the translated output.
 */
async function batchTranslateText(projectId, locationId, bucketName) {
  try {
    const inputConfigs = [
      {
        gcsSource: {
          inputUri: `gs://${bucketName}/input.txt`,
        },
        mimeType: 'text/plain',
      },
    ];
    const sourceLanguageCode = 'en-US';
    const targetLanguageCodes = ['es', 'fr'];
    const parent = `projects/${projectId}/locations/${locationId}`;
    const outputConfig = {
      gcsDestination: {
        outputUriPrefix: `gs://${bucketName}/output/`,
      },
    };

    const request = {
      parent,
      sourceLanguageCode,
      targetLanguageCodes,
      inputConfigs,
      outputConfig,
    };

    // Batch translation runs as a long-running operation
    const [operation] = await client.batchTranslateText(request);
    const [response] = await operation.promise();

    console.log(`Total characters: ${response.totalCharacters}`);
    console.log(`Translated characters: ${response.translatedCharacters}`);
  } catch (err) {
    console.error(
      `error: batchTranslateText failed for project=${projectId}, location=${locationId}, bucket=${bucketName}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { batchTranslateText };
// [END translate_v3beta1_translationservice_batch_translate_text]