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

// [START file_v1beta1_cloudfilestoremanager_snapshot_create]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Creates a snapshot of an existing Filestore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (zone or region, for example 'us-central1-c' or 'us-central1') where the Filestore instance is located.
 * @param {string} instanceId - The ID of the existing Filestore instance to snapshot (for example, 'example-filestore-instance').
 * @param {string} snapshotId - The caller-chosen ID to assign to the snapshot (for example, 'example-snapshot'). Must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function createSnapshot(projectId, locationId, instanceId, snapshotId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const snapshot = {
      description: 'Snapshot created for backup',
      labels: {
        environment: 'production',
      },
    };

    const request = {
      parent,
      snapshotId,
      snapshot,
    };

    // Initiate the long-running snapshot creation operation
    const [operation] = await client.createSnapshot(request);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Snapshot created: ${response.name}`);
    console.log(`Snapshot state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Snapshot already exists (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance or location not found (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Filestore instance is not in a READY state (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while creating snapshot (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    } else {
      console.error(`error: Failed to create snapshot (project=${projectId}, location=${locationId}, instance=${instanceId}, snapshot=${snapshotId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createSnapshot };
// [END file_v1beta1_cloudfilestoremanager_snapshot_create]