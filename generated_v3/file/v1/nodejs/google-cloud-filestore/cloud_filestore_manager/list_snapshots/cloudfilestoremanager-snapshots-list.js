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

// [START file_v1_cloudfilestoremanager_snapshots_list]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Lists Filestore snapshots for a specified instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (zone or region) of the Filestore instance (for example, 'us-central1-c').
 * @param {string} instanceId - The Filestore instance identifier (for example, 'example-filestore-instance').
 */
async function listSnapshots(projectId, locationId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const [snapshots] = await client.listSnapshots({parent});

    for (const snapshot of snapshots) {
      console.log(`Snapshot: ${snapshot.name}`);
      console.log(`  State: ${snapshot.state}`);
    }

    if (snapshots.length === 0) {
      console.log(`No snapshots found for instance ${instanceId}.`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for projects/${projectId}/locations/${locationId}/instances/${instanceId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for projects/${projectId}/locations/${locationId}/instances/${instanceId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided for projects/${projectId}/locations/${locationId}/instances/${instanceId}: ${err.message}`);
    } else {
      console.error(`error: Filestore API error (code ${err.code}) for projects/${projectId}/locations/${locationId}/instances/${instanceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSnapshots };
// [END file_v1_cloudfilestoremanager_snapshots_list]