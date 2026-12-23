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

// [START alloydb_v1alpha_alloydbadmin_restart_instance]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Restarts an existing AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance are located.
 * @param {string} clusterId - The caller-chosen identifier of the parent AlloyDB cluster.
 * @param {string} instanceId - The caller-chosen identifier of the AlloyDB instance to restart.
 */
async function restartInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

    const request = {
      name,
    };

    // Initiate the long-running restart operation and await its completion.
    const [operation] = await client.restartInstance(request);
    const [instance] = await operation.promise();

    console.log(`Resource ID: ${instance.name}`);
    if (instance.displayName) {
      console.log(`Display Name: ${instance.displayName}`);
    }
    if (instance.createTime && instance.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(instance.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (instance.instanceType !== undefined) {
      console.log(`Instance Type: ${instance.instanceType}`);
    }
    if (instance.state !== undefined) {
      console.log(`State: ${instance.state}`);
    }
    if (instance.uid) {
      console.log(`UID: ${instance.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: instance is not in a valid state to restart (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failed to restart AlloyDB instance (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { restartInstance };
// [END alloydb_v1alpha_alloydbadmin_restart_instance]