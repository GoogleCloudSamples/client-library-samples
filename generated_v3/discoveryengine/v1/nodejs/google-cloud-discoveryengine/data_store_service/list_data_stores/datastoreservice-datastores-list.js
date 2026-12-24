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

// [START discoveryengine_v1_datastoreservice_datastores_list]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine');

const client = new DataStoreServiceClient();

/**
 * Lists Discovery Engine data stores in a collection.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The location where the data stores are hosted (for example, 'global' or 'us').
 * @param {string} collectionId - The ID of the collection containing the data stores (for example, 'default_collection').
 */
async function listDataStores(projectId, locationId, collectionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const request = {
      parent,
    };

    const [dataStores] = await client.listDataStores(request);

    console.log(`Retrieved ${dataStores.length} data store(s):`);
    for (const dataStore of dataStores) {
      console.log(`- Name: ${dataStore.name}`);
      console.log(`  Display Name: ${dataStore.displayName}`);
    }
  } catch (err) {
    console.error(
      `error: listDataStores failed for project=${projectId}, location=${locationId}, collection=${collectionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listDataStores };
// [END discoveryengine_v1_datastoreservice_datastores_list]