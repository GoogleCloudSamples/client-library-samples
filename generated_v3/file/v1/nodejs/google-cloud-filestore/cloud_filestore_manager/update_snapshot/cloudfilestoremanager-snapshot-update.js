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

// [START file_v1_cloudfilestoremanager_snapshot_update]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');

const client = new CloudFilestoreManagerClient();

/**
 * Updates the description of an existing Filestore snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone or region) of the Filestore instance.
 * @param {string} instanceId - The Filestore instance ID.
 * @param {string} snapshotId - The Filestore snapshot ID.
 */
async function updateSnapshot(projectId, locationId, instanceId, snapshotId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const snapshot = {
      name: `projects/${projectId}/locations/${locationId}/instances/${instanceId}/snapshots/${snapshotId}`,
      description: 'Updated snapshot description',
    };

    const [operation] = await client.updateSnapshot({
      updateMask,
      snapshot,
    });

    const [response] = await operation.promise();
    console.log(`Snapshot updated: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: Failed to update snapshot ${snapshotId} in project ${projectId}, location ${locationId}, instance ${instanceId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { updateSnapshot };
// [END file_v1_cloudfilestoremanager_snapshot_update]