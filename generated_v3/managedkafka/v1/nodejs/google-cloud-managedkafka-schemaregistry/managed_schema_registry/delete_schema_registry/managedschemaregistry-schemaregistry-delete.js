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

// [START managedkafka_v1_managedschemaregistry_schemaregistry_delete]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

const client = new ManagedSchemaRegistryClient();

/**
 * Deletes a schema registry.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the SchemaRegistry instance is located (for example, 'us-central1').
 * @param {string} schemaRegistryId - The identifier of the SchemaRegistry to delete (for example, 'example-schema-registry').
 */
async function deleteSchemaRegistry(projectId, locationId, schemaRegistryId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}`;

    await client.deleteSchemaRegistry({
      name,
    });

    console.log(`Deleted schema registry: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Schema registry not found for project ${projectId}, location ${locationId}, schemaRegistry ${schemaRegistryId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project ${projectId}, location ${locationId}, schemaRegistry ${schemaRegistryId}: ${err.message}`);
    } else {
      console.error(`error: Failed to delete schema registry for project ${projectId}, location ${locationId}, schemaRegistry ${schemaRegistryId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSchemaRegistry };
// [END managedkafka_v1_managedschemaregistry_schemaregistry_delete]