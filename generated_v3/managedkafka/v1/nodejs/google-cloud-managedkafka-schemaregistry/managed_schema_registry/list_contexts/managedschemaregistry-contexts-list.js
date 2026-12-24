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

// [START managedkafka_v1_managedschemaregistry_contexts_list]
'use strict';

const {ManagedSchemaRegistryClient} = require('@google-cloud/managedkafka-schemaregistry');
const {status} = require('@grpc/grpc-js');

const client = new ManagedSchemaRegistryClient();

/**
 * Lists contexts for a Managed Kafka Schema Registry instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} schemaRegistryId - The identifier of the SchemaRegistry instance (for example, 'example-schemaregistry-id').
 */
async function listContexts(projectId, locationId, schemaRegistryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/schemaRegistries/${schemaRegistryId}`;
    const request = {
      parent,
    };

    const [response] = await client.listContexts(request);
    const rawData =
      response && response.data
        ? Buffer.from(response.data).toString('utf8')
        : '[]';
    const contexts = JSON.parse(rawData);

    console.log('Contexts:');
    if (Array.isArray(contexts)) {
      for (const context of contexts) {
        console.log(`- ${context}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Schema registry not found for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list contexts for project=${projectId}, location=${locationId}, schemaRegistry=${schemaRegistryId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { listContexts };
// [END managedkafka_v1_managedschemaregistry_contexts_list]