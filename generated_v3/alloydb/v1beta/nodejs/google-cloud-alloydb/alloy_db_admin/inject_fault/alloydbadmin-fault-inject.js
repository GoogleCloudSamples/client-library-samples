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

// [START alloydb_v1beta_alloydbadmin_inject_fault]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;

const client = new AlloyDBAdminClient();

/**
 * Injects a fault into an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the instance.
 * @param {string} instanceId - The ID of the AlloyDB instance to inject the fault into.
 */
async function injectFault(projectId, locationId, clusterId, instanceId) {
  try {
    const faultType = 'STOP_VM';
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

    const request = {
      name,
      faultType,
    };

    // InjectFault is a long-running operation; wait for operation completion.
    const [operation] = await client.injectFault(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Instance Type: ${response.instanceType}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to inject fault for project=${projectId} location=${locationId} cluster=${clusterId} instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { injectFault };
// [END alloydb_v1beta_alloydbadmin_inject_fault]