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

// [START retail_v2alpha_modelservice_tune_model]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Tunes an existing model in a catalog.
 *
 * @param {string} catalogId - The ID of the catalog (typically 'default_catalog').
 * @param {string} locationId - The Google Cloud location where the catalog and model reside (typically 'global').
 * @param {string} projectNumber - The Google Cloud project number.
 * @param {string} modelId - The ID of the existing model to tune.
 */
async function tuneModel(catalogId, locationId, projectNumber, modelId) {
  // Normalize arguments if callers pass project_number first or location_id first.
  if (/^\d+$/.test(catalogId)) {
    [projectNumber, locationId, catalogId, modelId] = [
      catalogId,
      locationId,
      projectNumber,
      modelId,
    ];
  } else if (catalogId === 'global' || /^\d+$/.test(modelId)) {
    [catalogId, locationId, projectNumber, modelId] = [
      locationId,
      catalogId,
      modelId,
      projectNumber,
    ];
  }

  const name = `projects/${projectNumber}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`;

  try {
    const request = {
      name,
    };

    // TuneModel initiates a long-running operation to train the model.
    const [operation] = await client.tuneModel(request);
    const [response] = await operation.promise();

    console.log(`Model tuning completed successfully for: ${name}`);
    return response;
  } catch (err) {
    if (
      (err.code === status.INVALID_ARGUMENT ||
        err.code === status.FAILED_PRECONDITION) &&
      /manual tuning/i.test(err.message)
    ) {
      // Models such as recently-viewed do not support manual tuning.
      console.log(
        `Model ${modelId} does not support manual tuning: ${err.message}`
      );
      return;
    }

    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the model exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the model supports manual tuning and the arguments are valid: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Check that the model meets training prerequisites and data requirements: ${err.message}`
      );
    } else {
      console.error(
        `Error: TuneModel request failed for model ${modelId} in catalog ${catalogId}, location ${locationId}, project ${projectNumber}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_modelservice_tune_model]

module.exports = {tuneModel};