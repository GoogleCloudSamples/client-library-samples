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

// [START gkebackup_v1_backupforgke_backup_create]
'use strict';

const {BackupForGKEClient} = require('@google-cloud/gke-backup');
const {status} = require('@grpc/grpc-js');

const client = new BackupForGKEClient();

/**
 * Use the createBackup method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupPlanId - ID of the BackupPlan (for example, 'example-backupplan-id')
 * @param {string} backupId - The client-provided short name for the Backup resource. Must be between 1 and 63 characters long, begin with a lowercase letter, end with a lowercase letter or number, and consist only of lowercase ASCII letters, numbers, and hyphens (for example, 'example-backup-id').
 */
async function createBackup(projectId, locationId, backupPlanId, backupId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/backupPlans/${backupPlanId}`;
    const backup = {
      description: 'Production backup created via Backup for GKE',
      labels: {
        environment: 'example-env',
      },
    };

    const request = {
      parent,
      backup,
      backupId,
    };

    // Initiate the long-running operation to create the backup
    const [operation] = await client.createBackup(request);

    // Wait for the long-running operation to finish
    const [response] = await operation.promise();

    console.log(`Backup created successfully: ${response.name}`);
    console.log(`Backup state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Backup ${backupId} already exists:`, err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error('Backup plan resource not found:', err.message);
    } else {
      console.error('Failed to create backup:', err.message);
    }
    throw err;
  }
}

module.exports = { createBackup };
// [END gkebackup_v1_backupforgke_backup_create]