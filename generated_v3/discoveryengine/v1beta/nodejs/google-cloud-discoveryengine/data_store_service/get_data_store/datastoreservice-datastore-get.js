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

// [START discoveryengine_v1beta_datastoreservice_datastore_get]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new DataStoreServiceClient();

/**
 * Retrieves the details of a specific DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the DataStore (for example, 'global' or a supported region).
 * @param {string} dataStoreId - The unique identifier of the DataStore to retrieve.
 */
async function getDataStore(projectId, locationId, dataStoreId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const request = {
      name,
    };

    const [response] = await client.getDataStore(request);

    console.log(`Data store retrieved: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Industry vertical: ${response.industryVertical}`);

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Data store not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing data store: ${err.message}`);
    } else {
      console.error(`API error retrieving data store: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getDataStore };
// [END discoveryengine_v1beta_datastoreservice_datastore_get]