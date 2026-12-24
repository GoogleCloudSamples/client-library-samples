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

// [START netapp_v1_netapp_snapshot_get]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Retrieves details of a NetApp snapshot.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region hosting the volume and snapshot (for example, 'us-central1').
 * @param {string} volumeId - Identifier of the parent NetApp volume (for example, 'example-volume').
 * @param {string} snapshotId - Identifier of the snapshot to retrieve (for example, 'example-snapshot').
 */
async function getSnapshot(projectId, locationId, volumeId, snapshotId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/snapshots/${snapshotId}`;

    const [snapshot] = await client.getSnapshot({name});

    console.log(`Snapshot retrieved: ${snapshot.name}`);
    if (snapshot.createTime && snapshot.createTime.seconds) {
      const createDate = new Date(Number(snapshot.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    console.log(`Description: ${snapshot.description}`);
    console.log(`State: ${snapshot.state}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve snapshot ${snapshotId} in project ${projectId}, location ${locationId}, volume ${volumeId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getSnapshot };
// [END netapp_v1_netapp_snapshot_get]