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

// [START alloydb_v1_alloydbadmin_instance_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Retrieves an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster resides (for example, 'us-central1').
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the instance. Must consist of lowercase letters, numbers, or hyphens.
 * @param {string} instanceId - The ID of the AlloyDB instance to retrieve. Sourced from an existing instance (1-63 characters, starting with a lowercase letter, containing lowercase letters, numbers, or hyphens).
 */
async function getInstance(projectId, locationId, clusterId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

  try {
    const [instance] = await client.getInstance({name});

    console.log(`Instance: ${instance.name}`);
    console.log(`State: ${instance.state}`);
    console.log(`Instance type: ${instance.instanceType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance not found (${name}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied retrieving instance (${name}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve instance (${name}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getInstance };
// [END alloydb_v1_alloydbadmin_instance_get]