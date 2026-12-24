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

// [START alloydb_v1alpha_alloydbadmin_instance_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Creates an AlloyDB primary instance within an existing cluster.
 *
 * @param {string} instanceId - The caller-chosen ID of the instance to create (for example, 'example-instance').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster resides (for example, 'us-central1').
 * @param {string} clusterId - The ID of the parent AlloyDB cluster.
 */
async function createInstance(instanceId, projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const instance = {
      instanceType: 'PRIMARY',
      machineConfig: {
        cpuCount: 2,
      },
    };

    const request = {
      parent,
      instanceId,
      instance,
    };

    // CreateInstance is a long-running operation; wait for resolution.
    const [operation] = await client.createInstance(request);
    const [response] = await operation.promise();

    console.log(`Created instance: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime) {
      console.log(`Creation Date: ${response.createTime.seconds}`);
    }
    console.log(`Instance Type: ${response.instanceType}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: Failed to create AlloyDB instance "${instanceId}" in cluster "${clusterId}" (project "${projectId}", location "${locationId}"): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createInstance };
// [END alloydb_v1alpha_alloydbadmin_instance_create]