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

// [START managedkafka_v1_managedschemaregistry_referencedschemas_list]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

const client = new ManagedSchemaRegistryClient();

/**
 * Lists schemas referenced by a specific schema version in Managed Service for Apache Kafka Schema Registry.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} schemaRegistryId - The caller-chosen ID of the Schema Registry instance.
 * @param {string} subjectId - The caller-specified ID or name of the subject (for example, topic name) under which the schema is registered.
 * @param {string} versionId - The version ID of the subject (for example, '1'), typically server-generated when registering a schema version.
 */
async function listReferencedSchemas(projectId, locationId, schemaRegistryId, subjectId, versionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}/subjects/${subjectId}/versions/${versionId}`;

    const [response] = await client.listReferencedSchemas({
      parent,
    });

    const rawData =
      response && response.data && response.data.length > 0
        ? Buffer.from(response.data).toString('utf8')
        : '[]';
    const referencedSchemaIds = JSON.parse(rawData);

    console.log(`Referenced schemas for version ${versionId}:`);
    for (const schemaId of referencedSchemaIds) {
      console.log(`Schema ID: ${schemaId}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found for project=${projectId} location=${locationId} schemaRegistry=${schemaRegistryId} subject=${subjectId} version=${versionId}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied for project=${projectId} location=${locationId} schemaRegistry=${schemaRegistryId} subject=${subjectId} version=${versionId}: ${err.message}`
      );
    } else if (err.code !== undefined) {
      console.error(
        `error: Google Cloud API error (code ${err.code}) for project=${projectId} location=${locationId} schemaRegistry=${schemaRegistryId} subject=${subjectId} version=${versionId}: ${err.message}`
      );
    } else {
      console.error(
        `error: failed to list referenced schemas for project=${projectId} location=${locationId} schemaRegistry=${schemaRegistryId} subject=${subjectId} version=${versionId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listReferencedSchemas };
// [END managedkafka_v1_managedschemaregistry_referencedschemas_list]