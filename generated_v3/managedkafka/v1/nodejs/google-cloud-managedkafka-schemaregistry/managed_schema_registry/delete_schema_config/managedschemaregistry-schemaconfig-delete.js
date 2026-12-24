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

// [START managedkafka_v1_managedschemaregistry_schemaconfig_delete]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes the schema configuration for a subject.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} schemaRegistryId - ID of the Schema Registry (for example, 'example-schema-registry-id')
 * @param {string} subjectId - ID of the Subject (for example, 'example-subject-id')
 */
async function deleteSchemaConfig(projectId, locationId, schemaRegistryId, subjectId) {
  const client = new ManagedSchemaRegistryClient();

  try {
    const name = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}/config/${subjectId}`;
    const request = {
      name,
    };

    await client.deleteSchemaConfig(request);
    console.log(`Deleted schema configuration: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Schema configuration not found for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}: ${err.message}`);
    } else {
      console.error(`error: Failed to delete schema configuration for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSchemaConfig };
// [END managedkafka_v1_managedschemaregistry_schemaconfig_delete]