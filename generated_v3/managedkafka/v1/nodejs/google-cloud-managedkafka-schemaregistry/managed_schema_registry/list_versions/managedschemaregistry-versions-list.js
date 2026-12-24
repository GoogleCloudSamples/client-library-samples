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

// [START managedkafka_v1_managedschemaregistry_versions_list]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');

const client = new ManagedSchemaRegistryClient();

/**
 * Lists all versions of a schema subject in Managed Schema Registry.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} schemaRegistryId - ID of the SchemaRegistry (for example, 'example-schemaregistry-id')
 * @param {string} subjectId - ID of the SchemaSubject (for example, 'example-subject-id' or a Kafka topic name)
 */
async function listVersions(projectId, locationId, schemaRegistryId, subjectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}/subjects/${subjectId}`;

    const request = {
      parent,
    };

    const [response] = await client.listVersions(request);
    const rawData =
      Buffer.isBuffer(response.data) || response.data instanceof Uint8Array
        ? Buffer.from(response.data).toString('utf8')
        : String(response.data || '[]');
    const versions = JSON.parse(rawData);
    console.log(`Retrieved ${versions.length} versions for subject ${subjectId}:`);
    for (const version of versions) {
      console.log(`- Version: ${version}`);
    }
  } catch (err) {
    console.error(
      `error: listVersions failed for project=${projectId} location=${locationId} schemaRegistry=${schemaRegistryId} subject=${subjectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listVersions };
// [END managedkafka_v1_managedschemaregistry_versions_list]