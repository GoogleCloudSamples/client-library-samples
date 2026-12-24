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

// [START discoveryengine_v1_searchtuningservice_custommodels_list]
'use strict';

const {SearchTuningServiceClient} = require('@google-cloud/discoveryengine');

/**
 * Lists custom models for a DataStore in Google Cloud Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} collectionId - The ID of the collection (for example, 'default_collection').
 * @param {string} dataStoreId - The ID of the DataStore (for example, 'default_data_store').
 */
async function listCustomModels(projectId, locationId, collectionId, dataStoreId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-discoveryengine.googleapis.com`;
  }
  const client = new SearchTuningServiceClient(clientOptions);
  const dataStore = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;

  try {
    const [response] = await client.listCustomModels({dataStore});
    if (response.models && response.models.length > 0) {
      console.log(`Retrieved ${response.models.length} custom model(s):`);
      for (const model of response.models) {
        console.log(`- Model ID: ${model.modelId}, Version: ${model.modelVersion}`);
      }
    } else {
      console.log('No custom models found.');
    }
  } catch (err) {
    console.error(
      `error: listCustomModels failed (project_id=${projectId}, location=${locationId}, collection_id=${collectionId}, data_store_id=${dataStoreId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {listCustomModels};
// [END discoveryengine_v1_searchtuningservice_custommodels_list]