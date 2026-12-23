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

// [START discoveryengine_v1beta_schemaservice_schemas_list]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new SchemaServiceClient();

/**
 * Lists schemas for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the data store is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 */
async function listSchemas(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const request = {
      parent,
    };

    const [schemas] = await client.listSchemas(request);
    for (const schema of schemas) {
      console.log(`Schema name: ${schema.name}`);
    }
  } catch (err) {
    console.error(
      `error: listSchemas failed for projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listSchemas };
// [END discoveryengine_v1beta_schemaservice_schemas_list]