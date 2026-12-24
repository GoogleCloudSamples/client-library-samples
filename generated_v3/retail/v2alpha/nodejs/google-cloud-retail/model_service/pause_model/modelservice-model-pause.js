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

// [START retail_v2alpha_modelservice_pause_model]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Use the pauseModel method
 *
 * @param {string} locationId - The Google Cloud location where the service is located (typically 'global').
 * @param {string} catalogId - The ID of the Retail catalog (typically 'default_catalog').
 * @param {string} modelId - The ID of the Retail model to pause.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function pauseModel(locationId, catalogId, modelId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`;

    const [response] = await client.pauseModel({name});

    console.log(`Paused model: ${response.name}`);
    console.log(`Model state: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Error: Verify the model is currently in a training state: ${err.message}`);
    } else {
      console.error(`Error: PauseModel request failed for model ${modelId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`);
    }
  }
}

// [END retail_v2alpha_modelservice_pause_model]

module.exports = { pauseModel };