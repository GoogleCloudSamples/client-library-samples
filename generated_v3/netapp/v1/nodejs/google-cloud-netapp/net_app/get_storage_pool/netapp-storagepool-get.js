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

// [START netapp_v1_netapp_storagepool_get]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Retrieves the details of a Cloud NetApp Volumes storage pool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the storage pool.
 * @param {string} storagePoolId - The identifier of the storage pool to retrieve.
 */
async function getStoragePool(projectId, locationId, storagePoolId) {
  const name = `projects/${projectId}/locations/${locationId}/storagePools/${storagePoolId}`;

  try {
    const [storagePool] = await client.getStoragePool({name});

    console.log(`Retrieved storage pool: ${storagePool.name}`);
    console.log(`Capacity (GiB): ${storagePool.capacityGib}`);
    console.log(`Service level: ${storagePool.serviceLevel}`);
    console.log(`State: ${storagePool.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: storage pool not found (projectId=${projectId}, locationId=${locationId}, storagePoolId=${storagePoolId})`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing storage pool (projectId=${projectId}, locationId=${locationId}, storagePoolId=${storagePoolId})`);
    } else {
      console.error(`error: failed to retrieve storage pool (projectId=${projectId}, locationId=${locationId}, storagePoolId=${storagePoolId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getStoragePool };
// [END netapp_v1_netapp_storagepool_get]