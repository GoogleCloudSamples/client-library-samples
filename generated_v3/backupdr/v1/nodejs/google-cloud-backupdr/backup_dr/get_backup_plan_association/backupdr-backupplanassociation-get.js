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

// [START backupdr_v1_backupdr_backupplanassociation_get]
'use strict';

const {BackupDRClient} = require('@google-cloud/backupdr');
const {status} = require('@grpc/grpc-js');

const client = new BackupDRClient();

/**
 * Use the getBackupPlanAssociation method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} backupPlanAssociationId - The ID of the existing BackupPlanAssociation to retrieve.
 */
async function getBackupPlanAssociation(projectId, locationId, backupPlanAssociationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/backupPlanAssociations/${backupPlanAssociationId}`;
    const request = {
      name,
    };

    const [response] = await client.getBackupPlanAssociation(request);

    console.log(`Retrieved backup plan association: ${response.name}`);
    console.log(`Backup plan: ${response.backupPlan}`);
    console.log(`Workload resource: ${response.resource}`);
    console.log(`Create time: ${response.createTime ? response.createTime.seconds : 'N/A'}`);

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Backup plan association not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing backup plan association: ${err.message}`);
    } else {
      console.error(`API error retrieving backup plan association: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getBackupPlanAssociation };
// [END backupdr_v1_backupdr_backupplanassociation_get]