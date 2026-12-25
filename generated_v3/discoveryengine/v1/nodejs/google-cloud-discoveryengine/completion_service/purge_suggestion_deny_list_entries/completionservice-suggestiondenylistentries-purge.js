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

// [START discoveryengine_v1_completionservice_purge_suggestion_deny_list_entries]
'use strict';

const {CompletionServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new CompletionServiceClient();

/**
 * Purge all suggestion deny list entries for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the data store (for example, 'global').
 * @param {string} collectionId - The ID of the Collection (for example, 'default_collection').
 * @param {string} dataStoreId - The ID of the DataStore (for example, 'default_data_store').
 */
async function purgeSuggestionDenyListEntries(projectId, locationId, collectionId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;

    const request = {
      parent,
    };

    const [operation] = await client.purgeSuggestionDenyListEntries(request);
    const [response] = await operation.promise();

    console.log(`Purged ${response.purgeCount || 0} suggestion deny list entries.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Data store resource not found (project=${projectId}, location=${locationId}, collection=${collectionId}, dataStore=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, collection=${collectionId}, dataStore=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: Purge operation failed (project=${projectId}, location=${locationId}, collection=${collectionId}, dataStore=${dataStoreId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { purgeSuggestionDenyListEntries };
// [END discoveryengine_v1_completionservice_purge_suggestion_deny_list_entries]