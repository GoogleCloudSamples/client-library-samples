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

// [START translate_v3_translationservice_dataset_get]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Retrieves a Translation dataset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the dataset is located (for example, 'us-central1').
 * @param {string} datasetId - The server-generated ID of the dataset to retrieve, obtainable from a ListDatasets or CreateDataset call.
 */
async function getDataset(projectId, locationId, datasetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/datasets/${datasetId}`;
    const request = {
      name,
    };

    const [dataset] = await client.getDataset(request);

    console.log(`Dataset name: ${dataset.name}`);
    console.log(`Display name: ${dataset.displayName}`);
    console.log(`Source language: ${dataset.sourceLanguageCode}`);
    console.log(`Target language: ${dataset.targetLanguageCode}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Dataset not found (${projectId}/${locationId}/${datasetId}): ${err.message}`);
    } else {
      console.error(`error: Google API error retrieving dataset (${projectId}/${locationId}/${datasetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getDataset };
// [END translate_v3_translationservice_dataset_get]