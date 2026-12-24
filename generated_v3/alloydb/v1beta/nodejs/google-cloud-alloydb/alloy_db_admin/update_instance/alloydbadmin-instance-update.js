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

// [START alloydb_v1beta_alloydbadmin_instance_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Updates the display name of an existing AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID.
 * @param {string} clusterId - The AlloyDB cluster ID.
 * @param {string} instanceId - The AlloyDB instance ID.
 */
async function updateInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const instance = {
      name: client.instancePath(projectId, locationId, clusterId, instanceId),
      displayName: 'example-updated-instance-name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [operation] = await client.updateInstance({
      instance,
      updateMask,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.instanceType !== undefined) {
      console.log(`Instance Type: ${response.instanceType}`);
    }
    if (response.state !== undefined) {
      console.log(`State: ${response.state}`);
    }
    if (response.uid !== undefined) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: operation failed precondition (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failed to update instance (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateInstance };
// [END alloydb_v1beta_alloydbadmin_instance_update]