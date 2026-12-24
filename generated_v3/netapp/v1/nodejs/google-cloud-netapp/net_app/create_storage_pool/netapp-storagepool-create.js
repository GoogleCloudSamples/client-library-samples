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

// [START netapp_v1_netapp_storagepool_create]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Creates a NetApp storage pool in the specified Google Cloud location.
 *
 * @param {string} storagePoolId - Caller-chosen ID for the new storage pool (for example, 'example-storage-pool').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the storage pool (for example, 'us-central1').
 * @param {string} networkId - The VPC network ID (for example, 'default').
 */
async function createStoragePool(storagePoolId, projectId, locationId, networkId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const storagePool = {
      serviceLevel: 'PREMIUM',
      capacityGib: 2048,
      network: `projects/${projectId}/global/networks/${networkId}`,
    };

    const request = {
      parent,
      storagePoolId,
      storagePool,
    };

    const [operation] = await client.createStoragePool(request);
    const [response] = await operation.promise();

    console.log(`Created storage pool: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`Capacity GiB: ${response.capacityGib}`);
    console.log(`Service Level: ${response.serviceLevel}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to create storage pool '${storagePoolId}' in project '${projectId}', location '${locationId}', network '${networkId}': ${err.message}`
    );
    throw err;
  }
}

module.exports = { createStoragePool };
// [END netapp_v1_netapp_storagepool_create]