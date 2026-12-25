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

// [START discoveryengine_v1_documentservice_documents_list]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new DocumentServiceClient();

/**
 * Lists documents in a specified branch of a data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 * @param {string} branchId - The Branch ID. Use 'default_branch' to list documents under the default branch.
 */
async function listDocuments(projectId, locationId, dataStoreId, branchId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;

    const request = {
      parent,
      pageSize: 10,
    };

    const [documents] = await client.listDocuments(request, {
      autoPaginate: false,
    });

    console.log(`Retrieved ${documents.length} document(s):`);
    for (const document of documents) {
      console.log(`- Document ID: ${document.id}`);
      console.log(`  Resource Name: ${document.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, branch=${branchId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, branch=${branchId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, branch=${branchId}: ${err.message}`);
    } else {
      console.error(`error: Google API error code ${err.code} for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, branch=${branchId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listDocuments };
// [END discoveryengine_v1_documentservice_documents_list]