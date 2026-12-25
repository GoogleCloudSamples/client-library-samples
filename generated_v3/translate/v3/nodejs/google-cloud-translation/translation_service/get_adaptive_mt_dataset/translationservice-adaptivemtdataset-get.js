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

// [START translate_v3_translationservice_adaptivemtdataset_get]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Retrieve an Adaptive MT dataset by resource ID.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} adaptiveMtDatasetId - The ID of the Adaptive MT dataset to retrieve.
 */
async function getAdaptiveMtDataset(projectId, locationId, adaptiveMtDatasetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${adaptiveMtDatasetId}`;

    const request = {
      name,
    };

    const [response] = await client.getAdaptiveMtDataset(request);

    console.log(`Dataset name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Source language code: ${response.sourceLanguageCode}`);
    console.log(`Target language code: ${response.targetLanguageCode}`);
    console.log(`Example count: ${response.exampleCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Adaptive MT dataset not found (projectId=${projectId}, locationId=${locationId}, adaptiveMtDatasetId=${adaptiveMtDatasetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing Adaptive MT dataset (projectId=${projectId}, locationId=${locationId}, adaptiveMtDatasetId=${adaptiveMtDatasetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, adaptiveMtDatasetId=${adaptiveMtDatasetId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve Adaptive MT dataset (projectId=${projectId}, locationId=${locationId}, adaptiveMtDatasetId=${adaptiveMtDatasetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAdaptiveMtDataset };
// [END translate_v3_translationservice_adaptivemtdataset_get]