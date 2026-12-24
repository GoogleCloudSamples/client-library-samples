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

// [START sqladmin_v1_sqlbackupsservice_backup_create]
'use strict';

const {v1} = require('@google-cloud/sql');

const client = new v1.SqlBackupsServiceClient({fallback: true});

/**
 * Creates an on-demand backup for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The ID of the Cloud SQL database instance to back up (for example, 'example-instance').
 */
async function createBackup(projectId, instanceId) {
  try {
    const parent = `projects/${projectId}`;
    const backup = {
      instance: instanceId,
      description: 'On-demand backup',
    };

    const [operation] = await client.createBackup({
      parent,
      backup,
    });

    console.log(`Backup operation started: ${operation.name}`);
  } catch (err) {
    console.error(`error: createBackup failed for project ${projectId}, instance ${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { createBackup };
// [END sqladmin_v1_sqlbackupsservice_backup_create]