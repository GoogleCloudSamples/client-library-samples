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

// [START discoveryengine_v1beta_completionservice_import_completion_suggestions]
'use strict';

const {v1beta} = require('@google-cloud/discoveryengine');

const client = new v1beta.CompletionServiceClient();

/**
 * Imports autocomplete completion suggestions into a Discovery Engine data store from BigQuery.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location for the data store (for example, 'global').
 * @param {string} collectionId - The ID of the collection (for example, 'default_collection').
 * @param {string} dataStoreId - The ID of the target data store (for example, 'example-datastore-id').
 * @param {string} datasetId - The BigQuery dataset ID containing the suggestions table (for example, 'example_dataset').
 * @param {string} tableId - The BigQuery table ID containing the suggestions (for example, 'example_table').
 */
async function importCompletionSuggestions(projectId, locationId, collectionId, dataStoreId, datasetId, tableId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}`;
    const bigquerySource = {
      projectId,
      datasetId,
      tableId,
    };

    const request = {
      parent,
      bigquerySource,
    };

    // ImportCompletionSuggestions is a long-running operation; await completion.
    const [operation] = await client.importCompletionSuggestions(request, {
      timeout: 120000,
    });
    const [response] = await operation.promise();

    const issueCount = Array.isArray(response?.errorSamples)
      ? response.errorSamples.length
      : 0;
    console.log(`DataStore ID: ${dataStoreId}`);
    console.log('Import Status: Completed');
    console.log(`Samples With Issues: ${issueCount}`);
  } catch (err) {
    console.error(
      `error: Failed to import completion suggestions for project=${projectId}, location=${locationId}, collection=${collectionId}, dataStore=${dataStoreId}, dataset=${datasetId}, table=${tableId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { importCompletionSuggestions };
// [END discoveryengine_v1beta_completionservice_import_completion_suggestions]