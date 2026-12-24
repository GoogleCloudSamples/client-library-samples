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

// [START discoveryengine_v1_schemaservice_schema_get]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine');

/**
 * Retrieves a Schema from a DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 * @param {string} schemaId - ID of the Schema (for example, 'example-schema-id')
 */
async function getSchema(projectId, locationId, dataStoreId, schemaId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new SchemaServiceClient(clientOptions);
  const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/schemas/${schemaId}`;

  try {
    const [schema] = await client.getSchema({
      name,
    });

    console.log(`Schema Name: ${schema.name}`);
    if (schema.jsonSchema) {
      console.log(`JSON Schema: ${schema.jsonSchema}`);
    } else if (schema.structSchema) {
      console.log(`Struct Schema: ${JSON.stringify(schema.structSchema)}`);
    }
  } catch (err) {
    console.error(
      `error: getSchema failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {getSchema};
// [END discoveryengine_v1_schemaservice_schema_get]