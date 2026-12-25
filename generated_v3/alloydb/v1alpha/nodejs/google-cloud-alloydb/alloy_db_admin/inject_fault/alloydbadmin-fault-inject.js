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

// [START alloydb_v1alpha_alloydbadmin_inject_fault]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Injects a fault into an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster and instance reside.
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} instanceId - The ID of the AlloyDB instance to inject the fault into.
 */
async function injectFault(projectId, locationId, clusterId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;
    const faultType = 'STOP_VM';

    const request = {
      name,
      faultType,
    };

    // Initiate the fault injection operation and await completion.
    const [operation] = await client.injectFault(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.instanceType) {
      console.log(`Instance Type: ${response.instanceType}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    console.error(
      `error: injectFault failed (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { injectFault };
// [END alloydb_v1alpha_alloydbadmin_inject_fault]