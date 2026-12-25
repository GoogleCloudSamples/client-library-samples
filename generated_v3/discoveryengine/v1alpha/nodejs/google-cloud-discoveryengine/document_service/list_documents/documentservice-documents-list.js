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

// [START discoveryengine_v1alpha_documentservice_documents_list]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine').v1alpha;

const client = new DocumentServiceClient();

/**
 * Lists documents in a Discovery Engine data store branch.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where the service is located.
 * @param {string} dataStoreId - The caller-chosen ID of the DataStore.
 * @param {string} branchId - The identifier of the Branch (for example, 'default_branch' or '0').
 */
async function listDocuments(projectId, locationId, dataStoreId, branchId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;
    const request = {
      parent,
    };

    const [documents] = await client.listDocuments(request);
    for (const document of documents) {
      console.log(`Document ID: ${document.id}`);
      console.log(`Document Name: ${document.name}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to list documents for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, branch=${branchId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listDocuments };
// [END discoveryengine_v1alpha_documentservice_documents_list]