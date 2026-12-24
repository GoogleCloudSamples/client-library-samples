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

// [START memorystore_v1_memorystore_export_backup]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');
const {status} = require('@grpc/grpc-js');

/**
 * Exports a Memorystore backup to a Google Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupCollectionId - ID of the BackupCollection (for example, 'example-backupcollection-id')
 * @param {string} backupId - ID of the Backup (for example, 'example-backup-id')
 * @param {string} gcsBucket - Google Cloud Storage bucket name (for example, 'example-bucket') where the backup is exported. The bucket must exist in the same region as the backup.
 */
async function exportBackup(projectId, locationId, backupCollectionId, backupId, gcsBucket) {
  const client = new MemorystoreClient();

  try {
    const name = `projects/${projectId}/locations/${locationId}/backupCollections/${backupCollectionId}/backups/${backupId}`;

    const request = {
      name,
      gcsBucket,
    };

    const [operation] = await client.exportBackup(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime?.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Backup Type: ${response.backupType}`);
    console.log(`Engine Version: ${response.engineVersion}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    const context = `projectId=${projectId} locationId=${locationId} backupCollectionId=${backupCollectionId} backupId=${backupId} gcsBucket=${gcsBucket}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Backup not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to export backup (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {exportBackup};
// [END memorystore_v1_memorystore_export_backup]