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

// [START discoveryengine_v1beta_documentservice_import_documents]
'use strict';

const {DocumentServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new DocumentServiceClient();

/**
 * Use the importDocuments method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} dataStoreId - The ID of the DataStore.
 * @param {string} branchId - The ID of the Branch, such as 'default_branch' or '0'.
 */
async function importDocuments(projectId, locationId, dataStoreId, branchId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/branches/${branchId}`;
    const inlineSource = {
      documents: [
        {
          id: 'example-document-id',
          structData: {
            title: 'Example Document Title',
          },
        },
      ],
    };
    const updateMask = {
      paths: ['struct_data'],
    };

    const request = {
      parent,
      inlineSource,
      updateMask,
    };

    const [operation] = await client.importDocuments(request);
    const [response] = await operation.promise();

    console.log(`Operation completed: ${operation.name}`);
    if (response.errorSamples && response.errorSamples.length > 0) {
      console.log(`Document import completed with ${response.errorSamples.length} errors.`);
    } else {
      console.log('Document import completed successfully.');
    }
  } catch (err) {
    if (err.code && Object.values(status).includes(err.code)) {
      console.error(`Google API error [code ${err.code}]: ${err.message}`);
      return;
    }
    console.error(`Execution error: ${err.message}`);
  }
}

module.exports = { importDocuments };
// [END discoveryengine_v1beta_documentservice_import_documents]