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

// [START discoveryengine_v1_completionservice_import_suggestion_deny_list_entries]
'use strict';

const {CompletionServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new CompletionServiceClient();

/**
 * Imports suggestion deny list entries into a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the data store is located (for example, 'global').
 * @param {string} collectionId - The collection ID (for example, 'default_collection').
 * @param {string} dataStoreId - The data store ID (for example, 'example-datastore-id').
 */
async function importSuggestionDenyListEntries(projectId, locationId, collectionId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;
    const inlineSource = {
      entries: [
        {
          blockPhrase: 'example-denied-phrase',
          matchOperator: 'EXACT_MATCH',
        },
      ],
    };

    const request = {
      parent,
      inlineSource,
    };

    // Initiate the long-running import operation and await completion
    const [operation] = await client.importSuggestionDenyListEntries(request);
    const [response] = await operation.promise();

    console.log(`Imported entries count: ${response.importedEntriesCount || 0}`);
  } catch (err) {
    if (
      err.code === status.INVALID_ARGUMENT ||
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED
    ) {
      console.error(
        `error: API error (${err.code}) importing suggestion deny list entries for project=${projectId}, location=${locationId}, collection=${collectionId}, dataStore=${dataStoreId}: ${err.message}`
      );
    } else {
      console.error(
        `error: failed to import suggestion deny list entries for project=${projectId}, location=${locationId}, collection=${collectionId}, dataStore=${dataStoreId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { importSuggestionDenyListEntries };
// [END discoveryengine_v1_completionservice_import_suggestion_deny_list_entries]