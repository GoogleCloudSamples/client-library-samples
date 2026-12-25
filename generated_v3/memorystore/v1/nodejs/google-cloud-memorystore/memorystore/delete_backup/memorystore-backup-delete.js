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

// [START memorystore_v1_memorystore_backup_delete]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient({fallback: 'rest'});

/**
 * Deletes a Memorystore backup.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupCollectionId - Server-generated identifier of the backup collection (for example, 'example-backupcollection-id'). Read from an existing BackupCollection or Instance.
 * @param {string} backupId - Identifier of the backup (for example, '20240515123000_1234'). Read from an existing Backup resource.
 */
async function deleteBackup(projectId, locationId, backupCollectionId, backupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupCollections/${backupCollectionId}/backups/${backupId}`;

    const [operation] = await client.deleteBackup({name});
    await operation.promise();

    console.log(`Backup deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} backupCollection=${backupCollectionId} backup=${backupId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION || err.code === 400 || err.code === 412) {
      console.error(`error: precondition failed for project=${projectId} location=${locationId} backupCollection=${backupCollectionId} backup=${backupId}: ${err.message}`);
    } else if (err.code) {
      console.error(`error: RPC error [${err.code}] for project=${projectId} location=${locationId} backupCollection=${backupCollectionId} backup=${backupId}: ${err.message}`);
    } else {
      console.error(`error: unexpected error for project=${projectId} location=${locationId} backupCollection=${backupCollectionId} backup=${backupId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteBackup };
// [END memorystore_v1_memorystore_backup_delete]