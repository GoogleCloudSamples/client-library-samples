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

// [START memorystore_v1beta_memorystore_backup_get]
'use strict';

const {v1beta} = require('@google-cloud/memorystore');

const client = new v1beta.MemorystoreClient({fallback: true});

/**
 * Retrieves details of a Memorystore backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the backup resides (for example, 'us-central1').
 * @param {string} backupCollectionId - The server-generated ID of the backup collection (for example, retrieved from an instance or ListBackupCollections).
 * @param {string} backupId - The ID of the backup to retrieve (for example, server-generated '20240515123000_1234' or caller-specified).
 */
async function getBackup(projectId, locationId, backupCollectionId, backupId) {
  const name = `projects/${projectId}/locations/${locationId}/backupCollections/${backupCollectionId}/backups/${backupId}`;

  try {
    const [backup] = await client.getBackup({name});

    console.log(`Backup Name: ${backup.name}`);
    console.log(`Backup State: ${backup.state}`);
    console.log(`Create Time: ${backup.createTime?.seconds ? new Date(backup.createTime.seconds * 1000).toISOString() : backup.createTime}`);
  } catch (err) {
    console.error(
      `error: getBackup failed for project=${projectId}, location=${locationId}, backupCollection=${backupCollectionId}, backup=${backupId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getBackup };
// [END memorystore_v1beta_memorystore_backup_get]