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

// [START translate_v3_translationservice_import_adaptive_mt_file]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Imports a file into an Adaptive MT dataset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Adaptive MT dataset is located (for example, 'us-central1').
 * @param {string} adaptiveMtDatasetId - The ID of the Adaptive MT dataset to import the file into.
 */
async function importAdaptiveMtFile(projectId, locationId, adaptiveMtDatasetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${adaptiveMtDatasetId}`;
    const fileInputSource = {
      displayName: 'sample_import_file.tsv',
      mimeType: 'text/tab-separated-values',
      content: Buffer.from(
        'Hello world\tBonjour le monde\nGood morning\tBonjour\n',
        'utf8'
      ),
    };

    const request = {
      parent,
      fileInputSource,
    };

    const [response] = await client.importAdaptiveMtFile(request);

    console.log(`Imported file: ${response.adaptiveMtFile.name}`);
    console.log(`Display name: ${response.adaptiveMtFile.displayName}`);
    console.log(`Entry count: ${response.adaptiveMtFile.entryCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the Adaptive MT dataset exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportAdaptiveMtFile request failed for dataset ${adaptiveMtDatasetId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_import_adaptive_mt_file]

module.exports = { importAdaptiveMtFile };