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

// [START alloydb_v1alpha_alloydbadmin_backup_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates an AlloyDB backup for an existing cluster.
 *
 * @param {string} backupId - Caller-specified ID of the backup to create.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} clusterId - The ID of the source AlloyDB cluster to back up.
 */
async function createBackup(backupId, projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const backup = {
      clusterName: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`,
    };

    const request = {
      parent,
      backupId,
      backup,
    };

    // Initiate long-running backup creation operation
    const [operation] = await client.createBackup(request);
    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Backup created: ${response.name}`);
    console.log(`Backup state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Backup already exists (project=${projectId}, location=${locationId}, cluster=${clusterId}, backup=${backupId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster or location not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, backup=${backupId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, cluster=${clusterId}, backup=${backupId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (project=${projectId}, location=${locationId}, cluster=${clusterId}, backup=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createBackup };
// [END alloydb_v1alpha_alloydbadmin_backup_create]