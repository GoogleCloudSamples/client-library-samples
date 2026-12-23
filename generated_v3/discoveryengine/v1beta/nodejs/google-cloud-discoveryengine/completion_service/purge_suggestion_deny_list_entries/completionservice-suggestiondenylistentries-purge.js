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

// [START discoveryengine_v1beta_completionservice_purge_suggestion_deny_list_entries]
'use strict';

const {CompletionServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new CompletionServiceClient();

/**
 * Purges all suggestion denylist entries for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} collectionId - The ID of the collection (for example, 'default_collection').
 * @param {string} dataStoreId - The ID of the DataStore to purge suggestion denylist entries from (for example, 'default_data_store').
 */
async function purgeSuggestionDenyListEntries(projectId, locationId, collectionId, dataStoreId) {
  try {
    const parent = client.projectLocationCollectionDataStorePath(
      projectId,
      locationId,
      collectionId,
      dataStoreId
    );

    const [operation] = await client.purgeSuggestionDenyListEntries({
      parent,
    });

    console.log(`Operation started: ${operation.name}`);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Purged entries count: ${response.purgeCount ?? 0}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Target resource not found (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}):`, err.message);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing resource (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}):`, err.message);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}):`, err.message);
    } else {
      console.error(`error: API operation failed (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}):`, err.message);
    }
    throw err;
  }
}

module.exports = { purgeSuggestionDenyListEntries };
// [END discoveryengine_v1beta_completionservice_purge_suggestion_deny_list_entries]