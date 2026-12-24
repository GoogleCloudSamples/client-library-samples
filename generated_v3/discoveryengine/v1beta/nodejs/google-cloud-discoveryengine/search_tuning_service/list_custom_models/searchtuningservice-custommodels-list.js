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

// [START discoveryengine_v1beta_searchtuningservice_custommodels_list]
'use strict';

const {SearchTuningServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SearchTuningServiceClient();

/**
 * Lists custom models for a given Data Store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location for the Data Store (for example, 'global').
 * @param {string} collectionId - The collection ID containing the Data Store (for example, 'default_collection').
 * @param {string} dataStoreId - The ID of the Data Store containing custom tuning models.
 */
async function listCustomModels(projectId, locationId, collectionId, dataStoreId) {
  const dataStore = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;
  try {
    const request = {
      dataStore,
    };

    const [response] = await client.listCustomModels(request);

    console.log(`Retrieved custom models for: ${dataStore}`);
    if (response.models && response.models.length > 0) {
      for (const model of response.models) {
        console.log(
          `- Name: ${model.name}, Display Name: ${model.displayName}, State: ${model.modelState}, Version: ${model.modelVersion}`
        );
      }
    } else {
      console.log('No custom models found for the specified Data Store.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for data store ${dataStore}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for data store ${dataStore}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for data store ${dataStore}: ${err.message}`);
    } else {
      console.error(`error: API request failed for data store ${dataStore}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listCustomModels };
// [END discoveryengine_v1beta_searchtuningservice_custommodels_list]