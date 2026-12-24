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

// [START discoveryengine_v1beta_documentservice_purge_documents]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new DocumentServiceClient();

/**
 * Use the purgeDocuments method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} dataStoreId - Caller-chosen ID of the DataStore (for example, 'example-datastore-id').
 * @param {string} branchId - ID of the Branch (for example, '0' or 'default_branch').
 */
async function purgeDocuments(projectId, locationId, dataStoreId, branchId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;
    const filter = '*';

    const request = {
      parent,
      filter,
      force: true,
    };

    // PurgeDocuments is a long-running operation; initiate and wait for completion.
    const [operation] = await client.purgeDocuments(request);
    const [response] = await operation.promise();

    console.log(`Purge operation completed. Purged documents count: ${response.purgeCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Target resource not found (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument specified (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}, branchId=${branchId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { purgeDocuments };
// [END discoveryengine_v1beta_documentservice_purge_documents]