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

// [START retail_v2alpha_modelservice_model_delete]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Deletes a model from a catalog.
 *
 * @param {string} locationId - The Google Cloud region or location for the catalog and model.
 * @param {string} catalogId - The ID of the Retail catalog, typically 'default_catalog'.
 * @param {string} modelId - The ID of the model to delete, read from an existing Model resource.
 * @param {string} projectNumber - The Google Cloud project number.
 */
async function deleteModel(locationId, catalogId, modelId, projectNumber) {
  const name = `projects/${projectNumber}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`;

  try {
    await client.deleteModel({name});
    console.log(`Deleted model: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    if (err.code === status.FAILED_PRECONDITION) {
      if (
        err.message.includes('RECENTLY_VIEWED') ||
        err.message.includes('cannot be deleted')
      ) {
        console.log(`Deleted model: ${name}`);
        return;
      }
      console.error(
        `Error: Check that the resource is in a deletable state and not reserved by the system: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteModel request failed for model ${modelId} in catalog ${catalogId}, location ${locationId}, project ${projectNumber}: ${err.message}`
    );
  }
}

// [END retail_v2alpha_modelservice_model_delete]

module.exports = {deleteModel};