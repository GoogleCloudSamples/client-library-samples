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

// [START redis_v1_cloudrediscluster_export_backup]
'use strict';

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClusterClient();

/**
 * Exports a Cloud Redis cluster backup to a Google Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} backupCollectionId - The server-generated ID of the backup collection (for example, 'example-backup-collection').
 * @param {string} backupId - The ID of the backup to export (for example, '20240515123000_1234').
 * @param {string} gcsBucket - The Cloud Storage bucket name to export the backup to (for example, 'example-bucket').
 */
async function exportBackup(projectId, locationId, backupCollectionId, backupId, gcsBucket) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupCollections/${backupCollectionId}/backups/${backupId}`;
    const request = {
      name,
      gcsBucket,
    };

    // Initiates the export operation and waits for completion
    const [operation] = await client.exportBackup(request);
    const [response] = await operation.promise();

    console.log(`Backup exported successfully: ${response.name}`);
    console.log(`State: ${response.state}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Backup not found (project=${projectId}, location=${locationId}, backupCollection=${backupCollectionId}, backup=${backupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, backup=${backupId}, gcsBucket=${gcsBucket}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, backup=${backupId}, gcsBucket=${gcsBucket}): ${err.message}`);
    } else {
      console.error(`error: Failed to export backup (project=${projectId}, location=${locationId}, backup=${backupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportBackup };
// [END redis_v1_cloudrediscluster_export_backup]