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

// [START translate_v3_translationservice_batch_translate_text]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Translates text in batch mode from a Cloud Storage input file to an output directory.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the batch translation job runs (for example, 'us-central1').
 * @param {string} bucketName - The Cloud Storage bucket name containing the input file and output directory.
 */
async function batchTranslateText(projectId, locationId, bucketName) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const inputConfigs = [
      {
        mimeType: 'text/plain',
        gcsSource: {
          inputUri: `gs://${bucketName}/input.txt`,
        },
      },
    ];
    const outputConfig = {
      gcsDestination: {
        outputUriPrefix: `gs://${bucketName}/translation_output/`,
      },
    };
    const sourceLanguageCode = 'en';
    const targetLanguageCodes = ['es'];

    const request = {
      parent,
      sourceLanguageCode,
      targetLanguageCodes,
      inputConfigs,
      outputConfig,
    };

    // Initiate the batch translation long-running operation
    const [operation] = await client.batchTranslateText(request);
    console.log(`Operation started: ${operation.name}`);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Total characters: ${response.totalCharacters}`);
    console.log(`Translated characters: ${response.translatedCharacters}`);
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: batchTranslateText invalid argument (projectId=${projectId}, locationId=${locationId}, bucketName=${bucketName}): ${err.details || err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: batchTranslateText resource not found (projectId=${projectId}, locationId=${locationId}, bucketName=${bucketName}): ${err.details || err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: batchTranslateText permission denied (projectId=${projectId}, locationId=${locationId}, bucketName=${bucketName}): ${err.details || err.message}`);
    } else if (err.code) {
      console.error(`error: batchTranslateText API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, bucketName=${bucketName}): ${err.details || err.message}`);
    } else {
      console.error(`error: batchTranslateText failed (projectId=${projectId}, locationId=${locationId}, bucketName=${bucketName}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { batchTranslateText };
// [END translate_v3_translationservice_batch_translate_text]