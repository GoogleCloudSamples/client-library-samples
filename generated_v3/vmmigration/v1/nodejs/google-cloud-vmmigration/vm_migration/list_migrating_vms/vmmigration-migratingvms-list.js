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

'use strict';

// [START vmmigration_v1_vmmigration_migratingvms_list]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Lists migrating VMs for a migration source.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location.
 * @param {string} sourceId - The ID of the migration source.
 */
async function listMigratingVms(projectId, locationId, sourceId) {
  try {
    const parent = client.sourcePath(projectId, locationId, sourceId);

    const request = {
      parent,
    };

    const [migratingVms] = await client.listMigratingVms(request);

    if (!migratingVms || migratingVms.length === 0) {
      console.log('No migrating VMs found.');
      return;
    }

    for (const vm of migratingVms) {
      console.log(`Migrating VM: ${vm.name}`);
      console.log(`State: ${vm.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListMigratingVms request failed for source ${sourceId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END vmmigration_v1_vmmigration_migratingvms_list]

module.exports = { listMigratingVms };