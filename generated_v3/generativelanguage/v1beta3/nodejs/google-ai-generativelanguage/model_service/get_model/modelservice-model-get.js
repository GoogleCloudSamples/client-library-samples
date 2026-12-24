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

// [START generativelanguage_v1beta3_modelservice_model_get]

const {ModelServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Use the getModel method
 *
 * @param {string} modelId - The identifier of the model. Server-generated; read from an existing Model resource (for example, via ListModels).
 */
async function getModel(modelId) {
  try {
    const name = `models/${modelId}`;
    const [model] = await client.getModel({name});

    console.log(`Model name: ${model.name}`);
    console.log(`Display name: ${model.displayName}`);
    console.log(`Description: ${model.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetModel request failed for model ${modelId}: ${err.message}`
    );
  }
}

// [END generativelanguage_v1beta3_modelservice_model_get]

module.exports = { getModel };