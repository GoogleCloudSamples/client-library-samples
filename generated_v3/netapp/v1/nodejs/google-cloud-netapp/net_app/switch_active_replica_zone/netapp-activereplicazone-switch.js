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

// [START netapp_v1_netapp_switch_active_replica_zone]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Switch the active and replica zones for a regional NetApp storage pool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the regional storage pool resides.
 * @param {string} storagePoolId - The resource ID of the regional storage pool.
 */
async function switchActiveReplicaZone(projectId, locationId, storagePoolId) {
  try {
    const name = client.storagePoolPath(projectId, locationId, storagePoolId);

    const [operation] = await client.switchActiveReplicaZone({
      name,
    });

    const [response] = await operation.promise();
    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Replica Zone: ${response.replicaZone}`);
    console.log(`State: ${response.state}`);
    console.log(`Zone: ${response.zone}`);
  } catch (err) {
    console.error(`error: failed to switch active replica zone for project=${projectId} location=${locationId} storagePool=${storagePoolId}: ${err.message}`);
    throw err;
  }
}

module.exports = { switchActiveReplicaZone };
// [END netapp_v1_netapp_switch_active_replica_zone]