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

// [START discoveryengine_v1beta_schemaservice_schema_delete]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SchemaServiceClient();

/**
 * Deletes a Discovery Engine schema.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 * @param {string} schemaId - ID of the Schema (for example, 'example-schema-id')
 */
async function deleteSchema(projectId, locationId, dataStoreId, schemaId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/schemas/${schemaId}`;

    const [operation] = await client.deleteSchema({name});
    console.log(`Waiting for schema deletion operation to complete: ${operation.name}`);

    await operation.promise();
    console.log(`Deleted schema: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: schema not found (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed for schema deletion (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete schema (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, schema=${schemaId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSchema };
// [END discoveryengine_v1beta_schemaservice_schema_delete]