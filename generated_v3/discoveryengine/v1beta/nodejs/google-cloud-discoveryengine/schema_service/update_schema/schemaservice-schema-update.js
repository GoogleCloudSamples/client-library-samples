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

// [START discoveryengine_v1beta_schemaservice_schema_update]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new SchemaServiceClient();

/**
 * Updates an existing Discovery Engine schema.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location/region of the data store (for example, 'global').
 * @param {string} dataStoreId - The ID of the parent DataStore.
 * @param {string} schemaId - The ID of the schema to update.
 */
async function updateSchema(projectId, locationId, dataStoreId, schemaId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/schemas/${schemaId}`;

    // Verify the schema exists prior to performing the update
    await client.getSchema({name});

    const schema = {
      name,
      jsonSchema: JSON.stringify({
        $schema: 'https://json-schema.org/draft/2020-12/schema',
        type: 'object',
        properties: {
          title: {
            type: 'string',
            indexable: true,
            searchable: true,
          },
          description: {
            type: 'string',
            indexable: true,
            searchable: true,
          },
        },
      }),
    };

    const [operation] = await client.updateSchema({schema});
    const [response] = await operation.promise();

    console.log(`Updated schema: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to update schema (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}, code=${err.code ?? 'unknown'}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateSchema };
// [END discoveryengine_v1beta_schemaservice_schema_update]