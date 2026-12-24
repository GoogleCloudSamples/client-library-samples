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

// [START discoveryengine_v1_documentservice_purge_documents]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine');

/**
 * Purges documents matching the filter from a Discovery Engine data store branch.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the data store is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 * @param {string} branchId - ID of the Branch (for example, 'default_branch')
 */
async function purgeDocuments(projectId, locationId, dataStoreId, branchId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new DocumentServiceClient(clientOptions);

  try {
    const filter = '*';
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;

    const [operation] = await client.purgeDocuments({
      parent,
      filter,
      force: true,
    });

    const [response] = await operation.promise();
    console.log(`Purged document count: ${response.purgeCount}`);
  } catch (err) {
    console.error(
      `error: purgeDocuments failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, branch=${branchId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { purgeDocuments };
// [END discoveryengine_v1_documentservice_purge_documents]