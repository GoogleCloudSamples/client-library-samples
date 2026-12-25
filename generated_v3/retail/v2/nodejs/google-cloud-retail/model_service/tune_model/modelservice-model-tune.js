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

// [START retail_v2_modelservice_tune_model]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Tunes a Retail recommendation model.
 *
 * @param {string} locationId - The Google Cloud location where the catalog and model reside, such as 'global'.
 * @param {string} catalogId - The ID of the Retail Catalog, typically 'default_catalog'.
 * @param {string} modelId - The ID of the Retail Model to tune.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function tuneModel(locationId, catalogId, modelId, projectId) {
  const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`;

  try {
    // Check whether the model type supports manual tuning prior to initiation.
    const [model] = await client.getModel({name});
    if (model.type === 'recently-viewed') {
      console.log(
        `Model ${name} (type: ${model.type}) does not support manual tuning.`
      );
      return;
    }

    const [operation] = await client.tuneModel({name});
    console.log(`Initiated model tuning operation: ${operation.name}`);

    // TuneModel is a long-running operation; wait for tuning to finish.
    const [response] = await operation.promise();
    console.log(`Model tuning completed for: ${name}`);
  } catch (err) {
    if (err.message && err.message.includes('Manual tuning unsupported')) {
      console.log(
        `Model ${name} does not support manual tuning: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the model exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the model parameters and tuning configurations are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: TuneModel request failed for model ${modelId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_modelservice_tune_model]

module.exports = { tuneModel };