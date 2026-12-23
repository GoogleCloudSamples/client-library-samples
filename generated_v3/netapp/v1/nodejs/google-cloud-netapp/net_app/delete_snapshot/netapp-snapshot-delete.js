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

// [START netapp_v1_netapp_snapshot_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Deletes a NetApp volume snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} volumeId - ID of the Volume (for example, 'example-volume-id')
 * @param {string} snapshotId - ID of the Snapshot to delete (for example, 'example-snapshot-id'). Read from an existing Snapshot resource name.
 */
async function deleteSnapshot(projectId, locationId, volumeId, snapshotId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/snapshots/${snapshotId}`;

    const [operation] = await client.deleteSnapshot({name});
    await operation.promise();

    console.log(`Deleted snapshot: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Snapshot not found (project=${projectId}, location=${locationId}, volume=${volumeId}, snapshot=${snapshotId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete snapshot (project=${projectId}, location=${locationId}, volume=${volumeId}, snapshot=${snapshotId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSnapshot };
// [END netapp_v1_netapp_snapshot_delete]