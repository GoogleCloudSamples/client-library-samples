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

// [START managedkafka_v1_managedschemaregistry_schemaversions_list]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

const client = new ManagedSchemaRegistryClient();

/**
 * Lists schema versions associated with a schema ID in Managed Service for Apache Kafka Schema Registry.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Schema Registry instance is located (for example, 'us-central1').
 * @param {string} schemaRegistryId - The caller-chosen ID of the Schema Registry instance (for example, 'example-schema-registry').
 * @param {string} schemaId - The ID of the schema (for example, '1').
 */
async function listSchemaVersions(projectId, locationId, schemaRegistryId, schemaId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}/schemas/ids/${schemaId}`;

    const request = {
      parent,
    };

    const [response] = await client.listSchemaVersions(request);
    const rawData = response.data ? Buffer.from(response.data).toString('utf8') : '[]';
    const versions = JSON.parse(rawData);

    console.log(`Retrieved ${versions.length} schema version(s).`);
    for (const version of versions) {
      console.log(`Subject: ${version.subject}, Version: ${version.version}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project ${projectId}, location ${locationId}, registry ${schemaRegistryId}, schema ${schemaId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project ${projectId}, location ${locationId}, registry ${schemaRegistryId}, schema ${schemaId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project ${projectId}, location ${locationId}, registry ${schemaRegistryId}, schema ${schemaId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error (${err.code}) for project ${projectId}, location ${locationId}, registry ${schemaRegistryId}, schema ${schemaId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSchemaVersions };
// [END managedkafka_v1_managedschemaregistry_schemaversions_list]