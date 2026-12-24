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

// [START alloydb_v1_alloydbadmin_backups_list]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Lists AlloyDB backups in a given location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the backups are located.
 */
async function listBackups(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    // Retrieve all backups matching the parent location path
    const [backups] = await client.listBackups(request);

    for (const backup of backups) {
      console.log(`Backup name: ${backup.name}`);
      console.log(`State: ${backup.state}`);
      console.log(`Cluster name: ${backup.clusterName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Specified location not found (project=${projectId}, location=${locationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Insufficient permissions to list backups (project=${projectId}, location=${locationId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid request arguments (project=${projectId}, location=${locationId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list backups (project=${projectId}, location=${locationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listBackups };
// [END alloydb_v1_alloydbadmin_backups_list]