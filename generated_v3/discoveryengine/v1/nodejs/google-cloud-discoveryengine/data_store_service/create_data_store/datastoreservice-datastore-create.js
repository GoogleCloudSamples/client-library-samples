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

// [START discoveryengine_v1_datastoreservice_datastore_create]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a data store in Google Cloud Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} collectionId - The ID of the collection (for example, 'default_collection').
 * @param {string} dataStoreId - The unique ID of the data store to create (for example, 'example-data-store-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 */
async function createDataStore(projectId, collectionId, dataStoreId, locationId) {
  const client = new DataStoreServiceClient(
    locationId === 'global'
      ? undefined
      : {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
  );

  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const dataStore = {
      displayName: 'Sample Data Store',
      industryVertical: 'GENERIC',
      contentConfig: 'NO_CONTENT',
    };

    const [operation] = await client.createDataStore({
      parent,
      dataStore,
      dataStoreId,
    });

    const [response] = await operation.promise();
    console.log(`Created data store: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Data store already exists: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.RESOURCE_EXHAUSTED) {
      console.error(`Resource quota exhausted: ${err.message}`);
    } else {
      console.error(`API operation failed with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDataStore };
// [END discoveryengine_v1_datastoreservice_datastore_create]