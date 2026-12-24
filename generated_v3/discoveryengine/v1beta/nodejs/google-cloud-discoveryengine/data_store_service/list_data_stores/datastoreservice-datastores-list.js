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

// [START discoveryengine_v1beta_datastoreservice_datastores_list]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new DataStoreServiceClient();

/**
 * Lists data stores in a collection.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} collectionId - The ID of the collection (for example, 'default_collection').
 */
async function listDataStores(projectId, locationId, collectionId) {
  const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;

  try {
    const request = {
      parent,
    };

    const [dataStores] = await client.listDataStores(request);

    for (const dataStore of dataStores) {
      console.log(`Data store: ${dataStore.name}`);
      console.log(`Display name: ${dataStore.displayName}`);
      if (dataStore.createTime) {
        console.log(`Create time: ${dataStore.createTime.seconds}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Collection not found (${parent}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing resource (${parent}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for ${parent}: ${err.message}`);
    } else {
      console.error(`error: API error listing data stores for ${parent}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listDataStores };
// [END discoveryengine_v1beta_datastoreservice_datastores_list]