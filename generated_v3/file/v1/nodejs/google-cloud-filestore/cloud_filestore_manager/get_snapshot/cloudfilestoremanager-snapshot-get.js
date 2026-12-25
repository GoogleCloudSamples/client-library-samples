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

// [START file_v1_cloudfilestoremanager_snapshot_get]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Use the getSnapshot method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (Google Cloud zone or region) of the Filestore instance (for example, 'us-central1-c').
 * @param {string} instanceId - The ID of the Filestore instance containing the snapshot.
 * @param {string} snapshotId - The ID of the snapshot to retrieve.
 */
async function getSnapshot(projectId, locationId, instanceId, snapshotId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/snapshots/${snapshotId}`;
    const request = {
      name,
    };

    const [snapshot] = await client.getSnapshot(request);

    console.log(`Snapshot name: ${snapshot.name}`);
    console.log(`Snapshot state: ${snapshot.state}`);
    console.log(`Description: ${snapshot.description}`);
    return snapshot;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Filestore snapshot not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied retrieving snapshot: ${err.message}`);
    } else {
      console.error(`Failed to retrieve snapshot: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSnapshot };
// [END file_v1_cloudfilestoremanager_snapshot_get]