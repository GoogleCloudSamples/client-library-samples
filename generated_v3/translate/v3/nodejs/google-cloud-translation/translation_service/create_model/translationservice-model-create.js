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

// [START translate_v3_translationservice_model_create]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Creates a translation model using an existing dataset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the model will be created (for example, 'us-central1').
 * @param {string} datasetId - The resource ID of the dataset used to train the model.
 */
async function createModel(projectId, locationId, datasetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const model = {
      displayName: 'example_model',
      dataset: `projects/${projectId}/locations/${locationId}/datasets/${datasetId}`,
    };

    const request = {
      parent,
      model,
    };

    const [operation] = await client.createModel(request);
    const [response] = await operation.promise();

    console.log(`Created model: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the dataset exists and the location matches: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Choose an unused display name for the model: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateModel failed for dataset ${datasetId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_model_create]

module.exports = {createModel};