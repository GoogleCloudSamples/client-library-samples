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

// [START retail_v2_modelservice_pause_model]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Use the pauseModel method
 *
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} catalogId - The Retail catalog ID (for example, 'default_catalog').
 * @param {string} modelId - The ID of the Retail model to pause.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function pauseModel(locationId, catalogId, modelId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`;

    const [model] = await client.pauseModel({name});

    console.log(`Model paused: ${model.name}`);
    console.log(`Model state: ${model.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the model exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the model is in a valid state to be paused: ${err.message}`
      );
    } else {
      console.error(
        `Error: PauseModel request failed for model ${modelId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_modelservice_pause_model]

module.exports = { pauseModel };