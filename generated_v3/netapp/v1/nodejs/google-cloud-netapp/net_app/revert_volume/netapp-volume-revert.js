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

// [START netapp_v1_netapp_revert_volume]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Reverts an existing volume to a specified snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} volumeId - ID of the Volume (for example, 'example-volume-id')
 * @param {string} snapshotId - The resource ID of the snapshot to revert to (for example, 'example-snapshot').
 */
async function revertVolume(projectId, locationId, volumeId, snapshotId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`;

    const request = {
      name,
      snapshotId,
    };

    const [operation] = await client.revertVolume(request);
    const [response] = await operation.promise();

    console.log(`Reverted volume: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Volume or snapshot not found (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}, snapshotId=${snapshotId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Operation precondition failed (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}, snapshotId=${snapshotId}): ${err.message}`);
    } else {
      console.error(`error: Failed to revert volume (projectId=${projectId}, locationId=${locationId}, volumeId=${volumeId}, snapshotId=${snapshotId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { revertVolume };
// [END netapp_v1_netapp_revert_volume]