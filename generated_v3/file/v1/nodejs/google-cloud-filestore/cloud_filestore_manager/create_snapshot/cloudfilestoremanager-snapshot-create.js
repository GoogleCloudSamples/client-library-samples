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

// [START file_v1_cloudfilestoremanager_snapshot_create]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Creates a snapshot of a Filestore instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud zone where the Filestore instance is located (for example, 'us-central1-c').
 * @param {string} instanceId - The ID of the Filestore instance to snapshot (for example, 'example-instance').
 * @param {string} snapshotId - The caller-chosen ID to use for the snapshot. Must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens, and cannot end with a hyphen (for example, 'example-snapshot').
 */
async function createSnapshot(projectId, locationId, instanceId, snapshotId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const snapshot = {
      description: 'Filestore instance snapshot',
    };

    const request = {
      parent,
      snapshotId,
      snapshot,
    };

    // CreateSnapshot initiates a long-running operation
    const [operation] = await client.createSnapshot(request);
    const [response] = await operation.promise();

    console.log(`Snapshot created: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: snapshot ${snapshotId} already exists in projects/${projectId}/locations/${locationId}/instances/${instanceId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: instance ${instanceId} or location ${locationId} not found in project ${projectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for projects/${projectId}/locations/${locationId}/instances/${instanceId}/snapshots/${snapshotId}: ${err.message}`);
    } else {
      console.error(`error: failed to create snapshot ${snapshotId} in projects/${projectId}/locations/${locationId}/instances/${instanceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createSnapshot };
// [END file_v1_cloudfilestoremanager_snapshot_create]