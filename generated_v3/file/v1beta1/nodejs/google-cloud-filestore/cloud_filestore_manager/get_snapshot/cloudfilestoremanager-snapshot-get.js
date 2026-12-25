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

// [START file_v1beta1_cloudfilestoremanager_snapshot_get]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Retrieves details of a Filestore snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud zone or region where the instance is located (for example, 'us-central1-c')
 * @param {string} instanceId - ID of the Filestore instance (for example, 'example-instance-id')
 * @param {string} snapshotId - ID of the snapshot (for example, 'example-snapshot-id')
 */
async function getSnapshot(projectId, locationId, instanceId, snapshotId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}/snapshots/${snapshotId}`;
    const request = {
      name,
    };

    const [snapshot] = await client.getSnapshot(request);
    console.log(`Creation date: ${snapshot.createTime ? new Date(Number(snapshot.createTime.seconds) * 1000).toISOString() : 'N/A'}`);
    console.log(`Filesystem used bytes: ${snapshot.filesystemUsedBytes}`);
    console.log(`Snapshot name: ${snapshot.name}`);
    console.log(`Snapshot state: ${snapshot.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Snapshot not found (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (${err.code}) (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSnapshot };
// [END file_v1beta1_cloudfilestoremanager_snapshot_get]