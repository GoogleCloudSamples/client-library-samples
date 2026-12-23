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

// [START netapp_v1_netapp_volume_create]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Creates a NetApp volume in a specified storage pool.
 *
 * @param {string} volumeId - Caller-chosen ID for the new volume. Must contain only letters, numbers, and hyphens, starting with a letter and ending with an alphanumeric character, with a maximum length of 63 characters (for example, 'example-volume').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the volume and storage pool reside (for example, 'us-central1').
 * @param {string} storagePoolId - The resource ID of the existing NetApp Storage Pool in which the volume is created (for example, 'example-pool').
 */
async function createVolume(volumeId, projectId, locationId, storagePoolId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const volume = {
      shareName: 'example-share',
      storagePool: storagePoolId,
      capacityGib: 1024,
      protocols: ['NFSV3'],
    };

    const [operation] = await client.createVolume({
      parent,
      volumeId,
      volume,
    });

    const [response] = await operation.promise();
    console.log(`Volume created: ${response.name}`);
  } catch (err) {
    console.error(
      `error: createVolume failed for project=${projectId}, location=${locationId}, storagePool=${storagePoolId}, volume=${volumeId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createVolume };
// [END netapp_v1_netapp_volume_create]