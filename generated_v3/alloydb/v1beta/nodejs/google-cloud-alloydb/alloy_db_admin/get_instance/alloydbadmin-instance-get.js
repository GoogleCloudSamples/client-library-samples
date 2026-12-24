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

// [START alloydb_v1beta_alloydbadmin_instance_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Use the getInstance method
 *
 * @param {string} projectId - The Google Cloud project ID hosting the AlloyDB cluster.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance reside (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen ID of the AlloyDB cluster containing the instance. Must be 1 to 63 characters long, starting with a letter and matching [a-z]([a-z0-9-]{0,61}[a-z0-9])?.
 * @param {string} instanceId - The caller-chosen ID of the AlloyDB instance to retrieve. Must be 1 to 63 characters long, starting with a letter and matching [a-z]([a-z0-9-]{0,61}[a-z0-9])?.
 */
async function getInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;
    const request = {
      name,
    };

    const [instance] = await client.getInstance(request);

    console.log(`Instance: ${instance.name}`);
    console.log(`State: ${instance.state}`);
    console.log(`Instance Type: ${instance.instanceType}`);
    console.log(`IP Address: ${instance.ipAddress}`);

    return instance;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Instance not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getInstance };
// [END alloydb_v1beta_alloydbadmin_instance_get]