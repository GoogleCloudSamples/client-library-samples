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

// [START translate_v3_translationservice_adaptivemtsentences_list]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the listAdaptiveMtSentences method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} adaptiveMtDatasetId - The resource ID of the Adaptive MT dataset.
 * @param {string} adaptiveMtFileId - The resource ID of the Adaptive MT file.
 */
async function listAdaptiveMtSentences(projectId, locationId, adaptiveMtDatasetId, adaptiveMtFileId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${adaptiveMtDatasetId}/adaptiveMtFiles/${adaptiveMtFileId}`;
    const request = {
      parent,
      pageSize: 50,
    };

    const [sentences] = await client.listAdaptiveMtSentences(request);

    for (const sentence of sentences) {
      console.log(`Sentence Name: ${sentence.name}`);
      console.log(`Source Sentence: ${sentence.sourceSentence}`);
      console.log(`Target Sentence: ${sentence.targetSentence}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListAdaptiveMtSentences request failed for file ${adaptiveMtFileId} in dataset ${adaptiveMtDatasetId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_adaptivemtsentences_list]

module.exports = { listAdaptiveMtSentences };