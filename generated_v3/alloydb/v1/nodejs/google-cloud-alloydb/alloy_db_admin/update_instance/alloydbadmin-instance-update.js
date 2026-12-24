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

// [START alloydb_v1_alloydbadmin_instance_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Updates the display name of an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the instance. Must match 1-63 lowercase alphanumeric characters or hyphens, starting with a letter.
 * @param {string} instanceId - The ID of the AlloyDB instance to update. Must match 1-63 lowercase alphanumeric characters or hyphens, starting with a letter.
 */
async function updateInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const instance = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`,
      displayName: 'updated-instance',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [operation] = await client.updateInstance({
      instance,
      updateMask,
    });
    const [response] = await operation.promise();

    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    console.log(`Resource ID: ${response.name}`);
    console.log(`State: ${response.state}`);
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: AlloyDB instance not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed updating AlloyDB instance (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument updating AlloyDB instance (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update AlloyDB instance (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateInstance };
// [END alloydb_v1_alloydbadmin_instance_update]