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

// [START generativelanguage_v1alpha_modelservice_models_list]

const {ModelServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new ModelServiceClient();

/**
 * Use the listModels method to retrieve available models.
 */
async function listModels() {
  try {
    const request = {
      pageSize: 10,
    };

    const [models] = await client.listModels(request);
    for (const model of models) {
      console.log(`Model: ${model.name}`);
      console.log(`Display Name: ${model.displayName}`);
      console.log(`Description: ${model.description}`);
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that required permissions are granted to the principal: ${err.message}`
      );
      return;
    }
    if (err.code === status.UNAUTHENTICATED) {
      console.error(
        `Error: Check that authentication credentials are valid and configured: ${err.message}`
      );
      return;
    }
    console.error(`Error: ListModels request failed: ${err.message}`);
  }
}

// [END generativelanguage_v1alpha_modelservice_models_list]

module.exports = { listModels };