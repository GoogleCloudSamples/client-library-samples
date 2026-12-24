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

// [START discoveryengine_v1_schemaservice_schema_delete]
'use strict';

const {SchemaServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new SchemaServiceClient();

/**
 * Use the deleteSchema method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the data store.
 * @param {string} dataStoreId - The caller-assigned identifier of the DataStore containing the schema.
 * @param {string} schemaId - The caller-assigned identifier of the Schema to delete (conforming to RFC-1034).
 */
async function deleteSchema(projectId, locationId, dataStoreId, schemaId) {
  const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/schemas/${schemaId}`;

  try {
    const request = {
      name,
    };

    // DeleteSchema initiates a long-running operation
    const [operation] = await client.deleteSchema(request);
    await operation.promise();

    console.log(`Deleted schema: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Schema not found: ${name}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed for schema deletion: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied when deleting schema: ${err.message}`);
    } else {
      console.error(`Failed to delete schema: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSchema };
// [END discoveryengine_v1_schemaservice_schema_delete]