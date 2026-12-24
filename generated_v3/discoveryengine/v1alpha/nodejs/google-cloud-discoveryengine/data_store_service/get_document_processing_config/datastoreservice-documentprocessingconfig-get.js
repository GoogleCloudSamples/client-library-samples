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

// [START discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_get]
'use strict';

const {DataStoreServiceClient} = require('@google-cloud/discoveryengine').v1alpha;

const client = new DataStoreServiceClient();

/**
 * Retrieves the document processing configuration for a DataStore.
 *
 * @param {string} locationId - The Google Cloud region or multi-region where the service is located (for example, 'global').
 * @param {string} dataStoreId - The unique identifier of the DataStore.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getDocumentProcessingConfig(locationId, dataStoreId, projectId) {
  const name = `projects/${projectId}/locations/${locationId}/collections/default_collection/dataStores/${dataStoreId}/documentProcessingConfig`;
  const request = {
    name,
  };

  try {
    const [response] = await client.getDocumentProcessingConfig(request);
    console.log(`Document processing config name: ${response.name}`);
  } catch (err) {
    console.error(`error: failed to get document processing config (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}): ${err.message}`);
    throw err;
  }
}

module.exports = { getDocumentProcessingConfig };
// [END discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_get]