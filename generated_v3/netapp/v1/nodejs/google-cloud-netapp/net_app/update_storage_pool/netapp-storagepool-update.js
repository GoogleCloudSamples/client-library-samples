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

// [START netapp_v1_netapp_storagepool_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Use the updateStoragePool method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the storage pool resides.
 * @param {string} storagePoolId - The ID of the existing NetApp storage pool to update.
 */
async function updateStoragePool(projectId, locationId, storagePoolId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const storagePool = {
      name: `projects/${projectId}/locations/${locationId}/storagePools/${storagePoolId}`,
      description: 'Updated description',
    };

    const request = {
      updateMask,
      storagePool,
    };

    const [operation] = await client.updateStoragePool(request);
    const [response] = await operation.promise();

    console.log(`Storage pool updated successfully: ${response.name}`);
    console.log(`Updated description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: storage pool ${storagePoolId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed updating storage pool ${storagePoolId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied updating storage pool ${storagePoolId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: API error updating storage pool ${storagePoolId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateStoragePool };
// [END netapp_v1_netapp_storagepool_update]