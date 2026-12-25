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

// [START netapp_v1_netapp_snapshot_create]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Creates a NetApp snapshot for an existing volume.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the parent volume is located (for example, 'us-central1').
 * @param {string} volumeId - The resource ID of the existing NetApp Volume (for example, 'example-volume').
 * @param {string} snapshotId - Caller-chosen unique identifier for the snapshot. Must contain only letters, numbers, and hyphens, starting with a letter, ending with an alphanumeric character, and up to 63 characters long (for example, 'example-snapshot').
 */
async function createSnapshot(projectId, locationId, volumeId, snapshotId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`;
    const snapshot = {
      description: 'Point-in-time snapshot created via NetApp API',
    };

    const request = {
      parent,
      snapshotId,
      snapshot,
    };

    // Submit request and await long-running operation completion
    const [operation] = await client.createSnapshot(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      const creationDate = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation Date: ${creationDate}`);
    }
    console.log(`Description: ${response.description ?? ''}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: snapshot ${snapshotId} already exists in project ${projectId}, location ${locationId}, volume ${volumeId}: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: parent volume ${volumeId} not found in project ${projectId}, location ${locationId} for snapshot ${snapshotId}: ${err.message}`
      );
    } else {
      console.error(
        `error: failed to create snapshot ${snapshotId} in project ${projectId}, location ${locationId}, volume ${volumeId}: ${err.message || err}`
      );
    }
    throw err;
  }
}

module.exports = { createSnapshot };
// [END netapp_v1_netapp_snapshot_create]