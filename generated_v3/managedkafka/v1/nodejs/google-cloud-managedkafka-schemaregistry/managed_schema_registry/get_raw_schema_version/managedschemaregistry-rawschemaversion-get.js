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

// [START managedkafka_v1_managedschemaregistry_rawschemaversion_get]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

const client = new ManagedSchemaRegistryClient();

/**
 * Retrieve the raw schema string for a specific version of a subject.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} schemaRegistryId - ID of the SchemaRegistry (for example, 'example-schemaregistry-id')
 * @param {string} subjectId - ID of the SchemaSubject (for example, 'example-subject-id')
 * @param {string} versionId - ID of the SchemaVersion (for example, '1')
 */
async function getRawSchemaVersion(projectId, locationId, schemaRegistryId, subjectId, versionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}/subjects/${subjectId}/versions/${versionId}`;

    const [response] = await client.getRawSchemaVersion({name});

    console.log(`Retrieved raw schema version for: ${name}`);
    if (response.contentType) {
      console.log(`Content type: ${response.contentType}`);
    }
    if (response.data) {
      console.log(`Schema definition: ${response.data.toString()}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Schema version not found (projectId=${projectId}, locationId=${locationId}, schemaRegistryId=${schemaRegistryId}, subjectId=${subjectId}, versionId=${versionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, schemaRegistryId=${schemaRegistryId}, subjectId=${subjectId}, versionId=${versionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve raw schema version (projectId=${projectId}, locationId=${locationId}, schemaRegistryId=${schemaRegistryId}, subjectId=${subjectId}, versionId=${versionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getRawSchemaVersion };
// [END managedkafka_v1_managedschemaregistry_rawschemaversion_get]