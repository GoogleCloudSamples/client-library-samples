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

// [START dataflow_v1beta3_snapshotsv1beta3_snapshot_get]
'use strict';

const {SnapshotsV1Beta3Client} = require('@google-cloud/dataflow');
const {status} = require('@grpc/grpc-js');

const client = new SnapshotsV1Beta3Client();

/**
 * Use the getSnapshot method
 *
 * @param {string} projectId - The ID of the Google Cloud project that the Dataflow snapshot belongs to.
 * @param {string} locationId - The Google Cloud region that contains the Dataflow snapshot (for example, "us-central1").
 * @param {string} snapshotId - The server-generated ID of the Dataflow snapshot. Read this ID from an existing snapshot response (for example, from creating or listing snapshots).
 */
async function getSnapshot(projectId, locationId, snapshotId) {
  try {
    const request = {
      projectId,
      location: locationId,
      snapshotId,
    };

    const [snapshot] = await client.getSnapshot(request);

    console.log(`Snapshot ID: ${snapshot.id}`);
    console.log(`Source Job ID: ${snapshot.sourceJobId}`);
    console.log(`State: ${snapshot.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Snapshot not found: ${snapshotId}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied for snapshot: ${snapshotId}`);
    } else {
      console.error(`Service error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSnapshot };
// [END dataflow_v1beta3_snapshotsv1beta3_snapshot_get]