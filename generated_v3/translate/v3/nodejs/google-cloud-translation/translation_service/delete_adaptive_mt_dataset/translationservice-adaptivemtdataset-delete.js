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

// [START translate_v3_translationservice_adaptivemtdataset_delete]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');

const client = new TranslationServiceClient();

/**
 * Deletes an Adaptive MT dataset.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Adaptive MT dataset is located (for example, 'us-central1').
 * @param {string} adaptiveMtDatasetId - The ID of the Adaptive MT dataset to delete (for example, 'example-dataset-id').
 */
async function deleteAdaptiveMtDataset(projectId, locationId, adaptiveMtDatasetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${adaptiveMtDatasetId}`;
    const request = {
      name,
    };

    await client.deleteAdaptiveMtDataset(request);
    console.log(`Deleted Adaptive MT dataset: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete Adaptive MT dataset (project=${projectId}, location=${locationId}, dataset=${adaptiveMtDatasetId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteAdaptiveMtDataset };
// [END translate_v3_translationservice_adaptivemtdataset_delete]