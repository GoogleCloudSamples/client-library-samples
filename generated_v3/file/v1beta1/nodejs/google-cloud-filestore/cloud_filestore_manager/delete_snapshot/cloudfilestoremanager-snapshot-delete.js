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

// [START file_v1beta1_cloudfilestoremanager_snapshot_delete]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Deletes a Filestore snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location (region or zone) of the Filestore instance (for example, 'us-central1-c').
 * @param {string} instanceId - The caller-chosen ID of the Filestore instance (for example, 'example-instance').
 * @param {string} snapshotId - The caller-chosen ID of the snapshot to delete (for example, 'example-snapshot').
 */
async function deleteSnapshot(projectId, locationId, instanceId, snapshotId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/snapshots/${snapshotId}`;

  try {
    const request = {
      name,
    };

    // DeleteSnapshot initiates a long-running operation
    const [operation] = await client.deleteSnapshot(request);
    await operation.promise();

    console.log(`Snapshot deleted: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Snapshot not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied deleting snapshot: ${name}`);
    } else {
      console.error(`Error deleting snapshot: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSnapshot };
// [END file_v1beta1_cloudfilestoremanager_snapshot_delete]