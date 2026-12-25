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

// [START retail_v2beta_modelservice_model_get]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Use the getModel method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The catalog ID (for example, 'default_catalog').
 * @param {string} modelId - The ID of the model to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getModel(locationId, catalogId, modelId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`;

    const request = {
      name,
    };

    const [model] = await client.getModel(request);

    console.log(`Model name: ${model.name}`);
    console.log(`Display name: ${model.displayName}`);
    console.log(`Model type: ${model.type}`);
    console.log(`Training state: ${model.trainingState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetModel request failed for model ${modelId} in project ${projectId}, location ${locationId}, catalog ${catalogId}: ${err.message}`
    );
  }
}

// [END retail_v2beta_modelservice_model_get]

module.exports = { getModel };