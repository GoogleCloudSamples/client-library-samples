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

// [START retail_v2_modelservice_model_update]

const {ModelServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Use the updateModel method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Retail location ID, such as 'global'.
 * @param {string} catalogId - The Retail catalog ID, typically 'default_catalog'.
 * @param {string} modelId - The ID of the Retail model to update.
 */
async function updateModel(projectId, locationId, catalogId, modelId) {
  try {
    const model = {
      name: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/models/${modelId}`,
      periodicTuningState: 'PERIODIC_TUNING_DISABLED',
    };
    const updateMask = {
      paths: ['periodic_tuning_state'],
    };

    const request = {
      model,
      updateMask,
    };

    const [response] = await client.updateModel(request);
    console.log(`Updated model: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateModel request failed for model ${modelId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_modelservice_model_update]

module.exports = { updateModel };