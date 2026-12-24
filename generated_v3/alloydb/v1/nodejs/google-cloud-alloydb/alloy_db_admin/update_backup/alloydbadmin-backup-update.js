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

// [START alloydb_v1_alloydbadmin_backup_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Updates the display name of an AlloyDB backup.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the AlloyDB backup (for example, 'us-central1').
 * @param {string} backupId - The ID of the existing AlloyDB backup to update. Must start with a lowercase letter, contain only lowercase letters, numbers, and hyphens (up to 63 characters), and end with a letter or number.
 */
async function updateBackup(projectId, locationId, backupId) {
  try {
    const backup = {
      name: `projects/${projectId}/locations/${locationId}/backups/${backupId}`,
      displayName: 'Updated Backup Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    // UpdateBackup initiates a long-running operation.
    const [operation] = await client.updateBackup({
      backup,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated backup: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Create time: ${createDate}`);
    }
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to update backup ${backupId} in ${projectId}/${locationId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { updateBackup };
// [END alloydb_v1_alloydbadmin_backup_update]