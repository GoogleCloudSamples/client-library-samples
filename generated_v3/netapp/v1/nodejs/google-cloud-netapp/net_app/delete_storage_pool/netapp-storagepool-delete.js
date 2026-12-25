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

// [START netapp_v1_netapp_storagepool_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Deletes a NetApp storage pool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the storage pool.
 * @param {string} storagePoolId - The ID of the storage pool to delete.
 */
async function deleteStoragePool(projectId, locationId, storagePoolId) {
  try {
    const name = client.storagePoolPath(projectId, locationId, storagePoolId);

    // DeleteStoragePool initiates a long-running operation.
    const [operation] = await client.deleteStoragePool({
      name,
    });
    await operation.promise();

    console.log(`Deleted storage pool: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: storage pool not found (project=${projectId}, location=${locationId}, storagePool=${storagePoolId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete storage pool (project=${projectId}, location=${locationId}, storagePool=${storagePoolId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteStoragePool };
// [END netapp_v1_netapp_storagepool_delete]