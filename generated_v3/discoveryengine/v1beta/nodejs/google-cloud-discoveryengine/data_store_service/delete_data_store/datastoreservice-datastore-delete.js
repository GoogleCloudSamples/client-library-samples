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

// [START discoveryengine_v1beta_datastoreservice_datastore_delete]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine');

const client = new DataStoreServiceClient();

/**
 * Deletes a data store using the deleteDataStore method.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the DataStore is located (for example, 'global', 'us', or 'eu').
 * @param {string} dataStoreId - The caller-chosen ID of the DataStore to delete (for example, 'example-datastore-id').
 */
async function deleteDataStore(projectId, locationId, dataStoreId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const request = {
      name,
    };

    // DeleteDataStore is a long-running operation; wait for operation completion.
    const [operation] = await client.deleteDataStore(request);
    await operation.promise();

    console.log(`Deleted data store: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete data store (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, code=${err.code || 'unknown'}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteDataStore };
// [END discoveryengine_v1beta_datastoreservice_datastore_delete]