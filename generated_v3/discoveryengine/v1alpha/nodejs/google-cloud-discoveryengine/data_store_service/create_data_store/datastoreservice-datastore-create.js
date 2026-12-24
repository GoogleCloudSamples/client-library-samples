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

// [START discoveryengine_v1alpha_datastoreservice_datastore_create]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

/**
 * Creates a data store in Discovery Engine.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - Location of the resource (for example, 'global').
 * @param {string} collectionId - ID of the collection (for example, 'default_collection').
 * @param {string} dataStoreId - Caller-chosen unique ID for the data store (for example, 'example-datastore-id').
 */
async function createDataStore(projectId, locationId, collectionId, dataStoreId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-discoveryengine.googleapis.com`;
  }
  const client = new DataStoreServiceClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const dataStore = {
      displayName: 'Example Data Store',
      industryVertical: 'GENERIC',
      solutionTypes: ['SOLUTION_TYPE_SEARCH'],
    };

    const request = {
      parent,
      dataStore,
      dataStoreId,
    };

    // CreateDataStore is a long-running operation; await completion.
    const [operation] = await client.createDataStore(request);
    const [response] = await operation.promise();

    console.log(`Created data store: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.RESOURCE_EXHAUSTED) {
      console.error(`Resource quota exceeded: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`Data store already exists: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Failed to create data store: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDataStore };
// [END discoveryengine_v1alpha_datastoreservice_datastore_create]