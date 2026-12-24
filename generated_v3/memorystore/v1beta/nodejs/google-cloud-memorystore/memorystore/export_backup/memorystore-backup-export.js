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

// [START memorystore_v1beta_memorystore_export_backup]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;

const client = new MemorystoreClient({fallback: 'rest'});

/**
 * Exports a Memorystore backup to a Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} backupCollectionId - The server-generated ID of the backup collection (for example, 'example-backupcollection-id').
 * @param {string} backupId - The ID of the backup to export (for example, '20240515123000_1234').
 * @param {string} gcsBucket - The Cloud Storage bucket name to export the backup to (for example, 'example-backup-bucket').
 */
async function exportBackup(projectId, locationId, backupCollectionId, backupId, gcsBucket) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupCollections/${backupCollectionId}/backups/${backupId}`;

    const request = {
      name,
      gcsBucket,
    };

    const [operation] = await client.exportBackup(request);
    console.log(`Export backup operation initiated: ${operation.name}`);

    const [response] = await operation.promise();
    console.log(`Backup exported successfully: ${response.name}`);
    return response;
  } catch (err) {
    console.error(
      `error: failed to export backup ${backupId} from collection ${backupCollectionId} (project=${projectId}, location=${locationId}, bucket=${gcsBucket}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { exportBackup };
// [END memorystore_v1beta_memorystore_export_backup]