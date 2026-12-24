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

// [START discoveryengine_v1_completionservice_purge_completion_suggestions]
'use strict';

const {CompletionServiceClient} = require('@google-cloud/discoveryengine');

const client = new CompletionServiceClient();

/**
 * Purges all completion suggestions for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection').
 * @param {string} dataStoreId - ID of the DataStore from which completion suggestions are purged.
 */
async function purgeCompletionSuggestions(projectId, locationId, collectionId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;

    const request = {
      parent,
    };

    // PurgeCompletionSuggestions is a long-running operation.
    const [operation] = await client.purgeCompletionSuggestions(request);
    console.log(`Operation initiated: ${operation.name}`);

    // Poll for the long-running operation to complete.
    let latestOperation = operation;
    for (let attempt = 0; attempt < 3 && !latestOperation.done; attempt++) {
      await new Promise(resolve => setTimeout(resolve, 10000));
      latestOperation = await client.checkPurgeCompletionSuggestionsProgress(operation.name);
    }

    if (latestOperation.error) {
      throw new Error(latestOperation.error.message || 'Purge completion suggestions operation failed.');
    }

    if (latestOperation.done) {
      const response = latestOperation.result || {};
      console.log('Purge completion suggestions completed successfully.');
      console.log(`Error samples count: ${response.errorSamples ? response.errorSamples.length : 0}`);
      console.log(`Purge succeeded: ${response.purgeSucceeded}`);
    } else {
      console.log('Purge completion suggestions operation is still in progress.');
      console.log(`Operation done: ${Boolean(latestOperation.done)}`);
    }
  } catch (err) {
    console.error(
      `error: purgeCompletionSuggestions failed for projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { purgeCompletionSuggestions };
// [END discoveryengine_v1_completionservice_purge_completion_suggestions]