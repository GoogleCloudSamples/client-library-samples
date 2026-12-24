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

// [START alloydb_v1_alloydbadmin_instance_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Use the createInstance method
 *
 * @param {string} instanceId - The ID of the instance to create. Must be unique within the parent cluster, start with a lowercase letter, and consist of 1 to 63 lowercase letters, numbers, and hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} clusterId - The ID of the parent AlloyDB cluster.
 */
async function createInstance(instanceId, projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const instance = {
      instanceType: 'PRIMARY',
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
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: instance already exists (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: createInstance failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}, code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createInstance };
// [END alloydb_v1_alloydbadmin_instance_create]