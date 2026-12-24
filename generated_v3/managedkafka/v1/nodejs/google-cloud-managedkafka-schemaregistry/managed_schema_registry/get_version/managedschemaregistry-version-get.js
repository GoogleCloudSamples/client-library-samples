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

// [START managedkafka_v1_managedschemaregistry_version_get]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

const client = new ManagedSchemaRegistryClient();

/**
 * Retrieves a schema version for a subject in a Managed Kafka Schema Registry.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} schemaRegistryId - ID of the SchemaRegistry (for example, 'example-schemaregistry-id')
 * @param {string} subjectId - ID of the Subject (for example, 'example-subject-id')
 * @param {string} versionId - ID of the Version (for example, 'example-version-id')
 */
async function getVersion(projectId, locationId, schemaRegistryId, subjectId, versionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}/subjects/${subjectId}/versions/${versionId}`;
    const request = {
      name,
    };

    const [response] = await client.getVersion(request);

    console.log(`Schema ID: ${response.schemaId}`);
    console.log(`Schema payload: ${response.schemaPayload}`);
    console.log(`Schema type: ${response.schemaType}`);
    console.log(`Subject: ${response.subject}`);
    console.log(`Version ID: ${response.versionId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Version not found for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}, version=${versionId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}, version=${versionId}: ${err.message}`);
    } else {
      console.error(`error: Failed to get version for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}, subject=${subjectId}, version=${versionId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getVersion };
// [END managedkafka_v1_managedschemaregistry_version_get]