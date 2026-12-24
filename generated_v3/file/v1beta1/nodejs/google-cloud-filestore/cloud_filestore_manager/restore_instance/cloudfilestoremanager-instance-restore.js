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

// [START file_v1beta1_cloudfilestoremanager_restore_instance]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore').v1beta1;

const client = new CloudFilestoreManagerClient();

/**
 * Restores a Filestore instance from a backup.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud zone where the instance is located (for example, 'us-central1-a')
 * @param {string} instanceId - ID of the instance (for example, 'example-instance-id')
 * @param {string} backupLocationId - The Google Cloud region where the backup is located (for example, 'us-central1')
 * @param {string} backupId - The ID of the Filestore backup to restore from (for example, 'example-backup-id')
 */
async function restoreInstance(projectId, locationId, instanceId, backupLocationId, backupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const fileShare = 'vol1';
    const sourceBackup = `projects/${projectId}/locations/${backupLocationId}/backups/${backupId}`;

    const request = {
      name,
      fileShare,
      sourceBackup,
    };

    const [operation] = await client.restoreInstance(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`State: ${response.state}`);
    console.log(`Tier: ${response.tier}`);
  } catch (err) {
    console.error(
      `error: failed to restore Filestore instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, backupLocationId=${backupLocationId}, backupId=${backupId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { restoreInstance };
// [END file_v1beta1_cloudfilestoremanager_restore_instance]