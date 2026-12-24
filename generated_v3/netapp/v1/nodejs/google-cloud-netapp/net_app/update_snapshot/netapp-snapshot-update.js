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

// [START netapp_v1_netapp_snapshot_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Updates the description of a NetApp volume snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the NetApp volume.
 * @param {string} volumeId - The ID of the NetApp volume containing the snapshot.
 * @param {string} snapshotId - The ID of the NetApp snapshot to update.
 */
async function updateSnapshot(projectId, locationId, volumeId, snapshotId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const snapshot = {
      name: `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/snapshots/${snapshotId}`,
      description: 'Updated snapshot description',
    };

    const [operation] = await client.updateSnapshot({
      updateMask,
      snapshot,
    });
    const [response] = await operation.promise();

    console.log(`Snapshot updated: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    console.error(
      `error: failed to update snapshot (project_id=${projectId}, location=${locationId}, volume_id=${volumeId}, snapshot_id=${snapshotId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateSnapshot };
// [END netapp_v1_netapp_snapshot_update]