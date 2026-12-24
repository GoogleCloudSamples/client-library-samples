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

// [START file_v1beta1_cloudfilestoremanager_snapshot_update]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Updates an existing Filestore snapshot description.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone or region, for example us-central1-c or us-central1).
 * @param {string} instanceId - The ID of the parent Filestore instance.
 * @param {string} snapshotId - The ID of the Filestore snapshot to update.
 */
async function updateSnapshot(projectId, locationId, instanceId, snapshotId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const snapshot = {
      name: `projects/${projectId}/locations/${locationId}/instances/${instanceId}/snapshots/${snapshotId}`,
      description: 'Updated Filestore snapshot description',
    };

    const request = {
      updateMask,
      snapshot,
    };

    // Initiate the long-running operation to update the snapshot.
    const [operation] = await client.updateSnapshot(request);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Snapshot updated successfully: ${response.name}`);
    console.log(`Updated description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Snapshot not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, snapshotId=${snapshotId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, snapshotId=${snapshotId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, snapshotId=${snapshotId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, snapshotId=${snapshotId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateSnapshot };
// [END file_v1beta1_cloudfilestoremanager_snapshot_update]