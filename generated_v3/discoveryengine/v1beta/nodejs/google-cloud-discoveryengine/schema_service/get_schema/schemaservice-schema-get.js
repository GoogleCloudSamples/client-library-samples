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

// [START discoveryengine_v1beta_schemaservice_schema_get]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a schema from a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the data store resides (for example, 'global' or 'us').
 * @param {string} dataStoreId - The caller-assigned ID of the DataStore containing the schema.
 * @param {string} schemaId - The caller-assigned ID of the schema to retrieve (for example, 'default_schema').
 */
async function getSchema(projectId, locationId, dataStoreId, schemaId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-discoveryengine.googleapis.com`;
  }
  const client = new SchemaServiceClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/schemas/${schemaId}`;

    const request = {
      name,
    };

    const [schema] = await client.getSchema(request);

    console.log(`Retrieved schema: ${schema.name}`);
    if (schema.jsonSchema) {
      console.log(`JSON Schema: ${schema.jsonSchema}`);
    }

    return schema;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Schema not found (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    } else if (typeof err.code === 'number') {
      console.error(`error: API error (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getSchema};
// [END discoveryengine_v1beta_schemaservice_schema_get]