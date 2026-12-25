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

// [START sqladmin_v1_sqlbackupsservice_backups_list]
'use strict';

const {SqlBackupsServiceClient} = require('@google-cloud/sql').v1;

const client = new SqlBackupsServiceClient({fallback: true});

/**
 * Lists backups for a project.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 */
async function listBackups(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const request = {
      parent,
    };

    const [backups] = await client.listBackups(request);
    console.log(`Listed ${backups.length} backups for project ${projectId}.`);
    for (const backup of backups) {
      console.log(`Backup name: ${backup.name}`);
    }
  } catch (err) {
    console.error(`error: failed to list backups for project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { listBackups };
// [END sqladmin_v1_sqlbackupsservice_backups_list]