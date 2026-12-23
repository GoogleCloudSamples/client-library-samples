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

// [START file_v1beta1_cloudfilestoremanager_backups_list]

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Use the listBackups method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for which to retrieve backup information, or '-' to list backups across all locations.
 */
async function listBackups(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [backups] = await client.listBackups({parent});

    for (const backup of backups) {
      console.log(`Backup: ${backup.name}`);
      console.log(`  State: ${backup.state}`);
      console.log(`  Capacity: ${backup.capacityGb} GiB`);
      console.log(`  Source instance: ${backup.sourceInstance}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent location exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the service account or caller has the required permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListBackups request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END file_v1beta1_cloudfilestoremanager_backups_list]

module.exports = { listBackups };