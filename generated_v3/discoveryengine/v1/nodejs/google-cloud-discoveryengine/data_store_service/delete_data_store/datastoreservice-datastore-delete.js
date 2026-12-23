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

// [START discoveryengine_v1_datastoreservice_datastore_delete]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Discovery Engine DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us').
 * @param {string} dataStoreId - The ID of the DataStore to delete (for example, 'example-datastore-id').
 */
async function deleteDataStore(projectId, locationId, dataStoreId) {
  const clientOptions = locationId === 'global'
    ? {}
    : {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`};
  const client = new DataStoreServiceClient(clientOptions);
  const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

  try {
    const request = {
      name,
    };

    // Initiate the long-running operation to delete the data store
    const [operation] = await client.deleteDataStore(request);

    // Wait for the operation to complete
    await operation.promise();

    console.log(`Successfully deleted DataStore: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: DataStore not found (project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Failed precondition deleting DataStore (project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete DataStore (project=${projectId}, location=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteDataStore };
// [END discoveryengine_v1_datastoreservice_datastore_delete]