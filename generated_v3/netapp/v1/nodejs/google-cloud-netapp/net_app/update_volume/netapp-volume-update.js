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

// [START netapp_v1_netapp_volume_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Updates the description of an existing NetApp volume.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the volume.
 * @param {string} volumeId - The ID of the NetApp volume to update.
 */
async function updateVolume(projectId, locationId, volumeId) {
  try {
    const updateMask = {
      paths: ['description'],
    };

    const volume = {
      name: `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`,
      description: 'Updated volume description',
    };

    const [operation] = await client.updateVolume({
      updateMask,
      volume,
    });

    const [response] = await operation.promise();

    console.log(`Volume updated: ${response.name}`);
    console.log(`Description: ${response.description}`);
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Volume not found (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Precondition check failed (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to update volume (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}, code=${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateVolume };
// [END netapp_v1_netapp_volume_update]