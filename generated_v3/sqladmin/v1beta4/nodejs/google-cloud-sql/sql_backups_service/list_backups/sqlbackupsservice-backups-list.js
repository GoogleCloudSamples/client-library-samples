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

// [START sqladmin_v1beta4_sqlbackupsservice_backups_list]
'use strict';

const {SqlBackupsServiceClient} = require('@google-cloud/sql').v1beta4;
const {status} = require('@grpc/grpc-js');

const client = new SqlBackupsServiceClient({fallback: true});

/**
 * Lists backups for a Cloud SQL project.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 */
async function listBackups(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const [backups] = await client.listBackups({parent});

    if (backups.length === 0) {
      console.log(`No backups found for project ${projectId}.`);
    } else {
      for (const backup of backups) {
        console.log(`Backup: ${backup.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied listing backups (projectId=${projectId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found listing backups (projectId=${projectId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument listing backups (projectId=${projectId}): ${err.message}`);
    } else {
      console.error(`error: failed to list backups (projectId=${projectId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listBackups };
// [END sqladmin_v1beta4_sqlbackupsservice_backups_list]