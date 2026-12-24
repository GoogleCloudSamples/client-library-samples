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

// [START translate_v3_translationservice_adaptivemtfile_get]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the getAdaptiveMtFile method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} adaptiveMtDatasetId - The resource ID of the Adaptive MT dataset.
 * @param {string} adaptiveMtFileId - The resource ID of the Adaptive MT file.
 */
async function getAdaptiveMtFile(projectId, locationId, adaptiveMtDatasetId, adaptiveMtFileId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${adaptiveMtDatasetId}/adaptiveMtFiles/${adaptiveMtFileId}`;

    const [response] = await client.getAdaptiveMtFile({name});

    console.log(`Adaptive MT file name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Entry count: ${response.entryCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetAdaptiveMtFile request failed for file ${adaptiveMtFileId} in dataset ${adaptiveMtDatasetId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_adaptivemtfile_get]

module.exports = { getAdaptiveMtFile };