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

'use strict';

// [START file_v1_cloudfilestoremanager_backups_list]

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Use the listBackups method
 *
 * @param {string} locationId - The Google Cloud region where Filestore backups are located (for example, 'us-central1'), or '-' to list backups across all locations.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listBackups(locationId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [backups] = await client.listBackups({parent});

    if (!backups || backups.length === 0) {
      console.log('No backups found.');
      return;
    }

    for (const backup of backups) {
      console.log(`Backup: ${backup.name}`);
      console.log(`  Capacity: ${backup.capacityGb} GiB`);
      console.log(`  Source instance: ${backup.sourceInstance}`);
      console.log(`  State: ${backup.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the project ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListBackups request failed for location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END file_v1_cloudfilestoremanager_backups_list]

module.exports = { listBackups };