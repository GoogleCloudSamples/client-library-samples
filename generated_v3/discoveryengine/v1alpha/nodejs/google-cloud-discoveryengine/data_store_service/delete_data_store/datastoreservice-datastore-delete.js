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

// [START discoveryengine_v1alpha_datastoreservice_datastore_delete]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new DataStoreServiceClient();

/**
 * Deletes an existing Discovery Engine DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the DataStore (for example, 'global').
 * @param {string} dataStoreId - The caller-assigned ID of the DataStore to delete.
 */
async function deleteDataStore(projectId, locationId, dataStoreId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const [operation] = await client.deleteDataStore({name});
    await operation.promise();

    console.log(`Deleted DataStore: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: DataStore does not exist (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed deleting DataStore (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete DataStore (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteDataStore };
// [END discoveryengine_v1alpha_datastoreservice_datastore_delete]