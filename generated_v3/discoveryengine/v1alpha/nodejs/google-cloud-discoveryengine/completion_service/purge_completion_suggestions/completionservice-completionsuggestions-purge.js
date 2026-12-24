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

// [START discoveryengine_v1alpha_completionservice_purge_completion_suggestions]
'use strict';

const {CompletionServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

/**
 * Purge completion suggestions for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project')
 * @param {string} locationId - The Google Cloud location (for example, 'global')
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore')
 */
async function purgeCompletionSuggestions(projectId, locationId, collectionId, dataStoreId) {
  const client = new CompletionServiceClient();
  const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;

  const request = {
    parent,
  };

  try {
    // Purge completion suggestions using a long-running operation
    const [operation] = await client.purgeCompletionSuggestions(request);
    console.log(`Purge completion suggestions operation started: ${operation.name}`);

    let currentOp = operation;
    const maxAttempts = 12;
    const pollIntervalMs = 5000;
    for (let i = 0; !currentOp.done && i < maxAttempts; i++) {
      await new Promise((resolve) => setTimeout(resolve, pollIntervalMs));
      currentOp = await client.checkPurgeCompletionSuggestionsProgress(operation.name);
    }

    if (currentOp.done) {
      if (currentOp.error) {
        throw new Error(`Purge operation failed: ${currentOp.error.message || JSON.stringify(currentOp.error)}`);
      }
      console.log('Successfully purged completion suggestions.');
      console.log(`Purge Succeeded: ${currentOp.result && currentOp.result.purgeSucceeded}`);
    } else {
      console.log(`Purge completion suggestions operation still in progress: ${operation.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for parent=${parent} (project_id=${projectId}, location=${locationId}, collection_id=${collectionId}, data_store_id=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for parent=${parent} (project_id=${projectId}, location=${locationId}, collection_id=${collectionId}, data_store_id=${dataStoreId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for parent=${parent} (project_id=${projectId}, location=${locationId}, collection_id=${collectionId}, data_store_id=${dataStoreId}): ${err.message}`);
    } else {
      console.error(`error: Failed to purge completion suggestions for parent=${parent} (project_id=${projectId}, location=${locationId}, collection_id=${collectionId}, data_store_id=${dataStoreId}): ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = { purgeCompletionSuggestions };
// [END discoveryengine_v1alpha_completionservice_purge_completion_suggestions]