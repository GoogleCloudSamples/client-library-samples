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

// [START netapp_v1_netapp_volume_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Deletes a NetApp volume.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the volume.
 * @param {string} volumeId - The identifier of the NetApp volume to delete. Must contain only letters, numbers, and hyphens, starting with a letter and ending with a letter or number (maximum 63 characters).
 */
async function deleteVolume(projectId, locationId, volumeId) {
  try {
    const name = client.volumePath(projectId, locationId, volumeId);

    // Initialize the deletion request and await the long-running operation
    const [operation] = await client.deleteVolume({name});
    console.log(`Deletion initiated for volume: ${name}`);

    await operation.promise();
    console.log(`Volume successfully deleted: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete volume (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteVolume };
// [END netapp_v1_netapp_volume_delete]