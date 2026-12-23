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

// [START translate_v3_translationservice_adaptivemtfile_delete]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Deletes an Adaptive MT file from a dataset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Adaptive MT resources reside (for example, 'us-central1').
 * @param {string} datasetId - The ID of the Adaptive MT dataset containing the file.
 * @param {string} fileId - The ID of the Adaptive MT file to delete.
 */
async function deleteAdaptiveMtFile(projectId, locationId, datasetId, fileId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/adaptiveMtDatasets/${datasetId}/adaptiveMtFiles/${fileId}`;

    const request = {
      name,
    };

    await client.deleteAdaptiveMtFile(request);
    console.log(`Deleted Adaptive MT file: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Adaptive MT file not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to delete Adaptive MT file: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAdaptiveMtFile };
// [END translate_v3_translationservice_adaptivemtfile_delete]