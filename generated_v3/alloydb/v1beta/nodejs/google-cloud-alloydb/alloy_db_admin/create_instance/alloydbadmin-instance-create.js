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

// [START alloydb_v1beta_alloydbadmin_instance_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates a primary instance within an AlloyDB cluster.
 *
 * @param {string} instanceId - The caller-chosen ID for the new instance. Must start with a lowercase letter, contain only lowercase letters, digits, and hyphens, and be 1-63 characters long.
 * @param {string} projectId - The Google Cloud project ID where the AlloyDB cluster resides.
 * @param {string} locationId - The Google Cloud region where the cluster and instance are located (for example, 'us-central1').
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

    // CreateInstance is a long-running operation; await its completion.
    const [operation] = await client.createInstance(request);
    const [response] = await operation.promise();

    console.log(`Created instance: ${response.name}`);
    console.log(`Instance state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Instance ${instanceId} already exists in cluster ${clusterId}.`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Parent cluster ${clusterId} not found in location ${locationId}.`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while creating instance ${instanceId}.`);
    } else {
      console.error(`Failed to create instance: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createInstance };
// [END alloydb_v1beta_alloydbadmin_instance_create]