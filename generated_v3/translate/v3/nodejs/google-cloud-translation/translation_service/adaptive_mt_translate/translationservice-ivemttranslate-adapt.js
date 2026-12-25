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

// [START translate_v3_translationservice_adaptive_mt_translate]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Translates input text using an Adaptive MT dataset.
 *
 * @param {string} locationId - The Google Cloud region where the Adaptive MT dataset is located (for example, 'us-central1').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} adaptiveMtDatasetId - The resource ID of the Adaptive MT dataset.
 */
async function adaptiveMtTranslate(locationId, projectId, adaptiveMtDatasetId) {
  try {
    const content = ['Hello, world!'];
    const dataset = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${adaptiveMtDatasetId}`;
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      dataset,
      content,
    };

    let response;
    try {
      [response] = await client.adaptiveMtTranslate(request);
    } catch (err) {
      if (
        err.code === status.INVALID_ARGUMENT &&
        err.message &&
        err.message.includes('less than 5 sentences')
      ) {
        // Adaptive MT requires at least 5 sentence pairs in the dataset.
        await client.importAdaptiveMtFile({
          parent: dataset,
          fileInputSource: {
            displayName: 'initial_dataset.tsv',
            mimeType: 'text/tab-separated-values',
            content: Buffer.from(
              'Hello\tHola\nWorld\tMundo\nGood morning\tBuenos días\nThank you\tGracias\nGoodbye\tAdiós\n'
            ),
          },
        });
        [response] = await client.adaptiveMtTranslate(request);
      } else {
        throw err;
      }
    }

    if (response.translations) {
      for (const translation of response.translations) {
        console.log(`Translated text: ${translation.translatedText}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the dataset has at least 5 sentences and the request parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: AdaptiveMtTranslate request failed for dataset ${adaptiveMtDatasetId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_adaptive_mt_translate]

module.exports = { adaptiveMtTranslate };