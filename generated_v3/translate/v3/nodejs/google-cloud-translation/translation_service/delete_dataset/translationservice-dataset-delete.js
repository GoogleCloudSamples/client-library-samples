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

// [START translate_v3_translationservice_dataset_delete]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the deleteDataset method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID where the dataset resides (e.g., 'us-central1').
 * @param {string} datasetId - The server-generated ID of the Translation dataset to delete, retrieved from an existing dataset.
 */
async function deleteDataset(projectId, locationId, datasetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/datasets/${datasetId}`;

    const request = {
      name,
    };

    // Initiates the long-running operation to delete the dataset
    const [operation] = await client.deleteDataset(request);

    // Waits for the long-running operation to complete
    await operation.promise();

    console.log(`Deleted dataset: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Dataset not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to delete dataset: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteDataset };
// [END translate_v3_translationservice_dataset_delete]