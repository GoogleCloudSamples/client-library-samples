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

// [START redis_v1beta1_cloudrediscluster_backup_delete]
'use strict';

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClusterClient();

/**
 * Deletes a Redis cluster backup.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupCollectionId - The server-generated ID of the backup collection, retrieved from an existing Redis cluster or ListBackupCollections response.
 * @param {string} backupId - The ID of the backup to delete, retrieved from an existing Backup or ListBackups response.
 */
async function deleteBackup(projectId, locationId, backupCollectionId, backupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupCollections/${backupCollectionId}/backups/${backupId}`;

    // Initiates the long-running operation to delete the backup
    const [operation] = await client.deleteBackup({name});

    // Waits for the operation to complete
    await operation.promise();

    console.log(`Deleted backup: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: backup not found (projectId=${projectId}, locationId=${locationId}, backupCollectionId=${backupCollectionId}, backupId=${backupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting backup (projectId=${projectId}, locationId=${locationId}, backupCollectionId=${backupCollectionId}, backupId=${backupId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete backup (projectId=${projectId}, locationId=${locationId}, backupCollectionId=${backupCollectionId}, backupId=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteBackup };
// [END redis_v1beta1_cloudrediscluster_backup_delete]