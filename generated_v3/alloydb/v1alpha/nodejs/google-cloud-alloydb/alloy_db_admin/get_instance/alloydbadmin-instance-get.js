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

// [START alloydb_v1alpha_alloydbadmin_instance_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Retrieves details of an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID where the AlloyDB cluster and instance reside.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance are located (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen ID of the parent AlloyDB cluster. Conforms to 1-63 lowercase alphanumeric characters or hyphens, starting with a letter and ending with a letter or digit.
 * @param {string} instanceId - The caller-chosen ID of the AlloyDB instance to retrieve. Conforms to 1-63 lowercase alphanumeric characters or hyphens, starting with a letter and ending with a letter or digit.
 */
async function getInstance(projectId, locationId, clusterId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

  try {
    const request = {
      name,
    };

    const [instance] = await client.getInstance(request);

    console.log(`Instance retrieved: ${instance.name}`);
    console.log(`Instance state: ${instance.state}`);
    console.log(`Instance type: ${instance.instanceType}`);
    console.log(`IP address: ${instance.ipAddress}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance ${name} not found.`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied when accessing instance ${name}.`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided for instance ${name}: ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve instance ${name} (gRPC code ${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getInstance };
// [END alloydb_v1alpha_alloydbadmin_instance_get]