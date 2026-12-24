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

// [START discoveryengine_v1beta_schemaservice_schema_create]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new SchemaServiceClient();

/**
 * Creates a Schema under a Discovery Engine DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global' or 'us').
 * @param {string} dataStoreId - ID of an existing DataStore (for example, 'example-datastore-id').
 * @param {string} schemaId - Caller-specified unique ID for the Schema, conforming to RFC-1034 with a limit of 63 characters (for example, 'example-schema-id').
 */
async function createSchema(projectId, locationId, dataStoreId, schemaId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
    const schema = {
      jsonSchema: JSON.stringify({
        $schema: 'https://json-schema.org/draft/2020-12/schema',
        type: 'object',
        properties: {},
      }),
    };

    const request = {
      parent,
      schema,
      schemaId,
    };

    const [operation] = await client.createSchema(request);
    const [response] = await operation.promise();

    console.log(`Schema created: ${response.name}`);
  } catch (err) {
    console.error(
      `error: createSchema failed for projectId=${projectId} locationId=${locationId} dataStoreId=${dataStoreId} schemaId=${schemaId} code=${err.code}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createSchema };
// [END discoveryengine_v1beta_schemaservice_schema_create]