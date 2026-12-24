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

// [START datamigration_v1_datamigrationservice_generate_ssh_script]
'use strict';

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Generates an SSH configuration script for establishing a bastion host connection.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the migration job is located.
 * @param {string} migrationJobId - The ID of the migration job.
 * @param {string} vm - The name of the bastion VM instance to use or create.
 */
async function generateSshScript(projectId, locationId, migrationJobId, vm) {
  try {
    const vmCreationConfig = {
      vmMachineType: 'n1-standard-1',
      vmZone: `${locationId}-a`,
      subnet: 'default',
    };

    const migrationJob = client.migrationJobPath(
      projectId,
      locationId,
      migrationJobId
    );

    const request = {
      migrationJob,
      vm,
      vmPort: 22,
      vmCreationConfig,
    };

    const [response] = await client.generateSshScript(request);
    console.log('Generated SSH script successfully.');
    console.log(`Migration Job: ${migrationJob}`);
    console.log(`Script Length: ${response.script.length} bytes`);
    console.log(`VM: ${vm}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: migration job not found (project=${projectId}, location=${locationId}, migrationJob=${migrationJobId}, vm=${vm}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument for generateSshScript (project=${projectId}, location=${locationId}, migrationJob=${migrationJobId}, vm=${vm}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to generate SSH script (code=${err.code}, project=${projectId}, location=${locationId}, migrationJob=${migrationJobId}, vm=${vm}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { generateSshScript };
// [END datamigration_v1_datamigrationservice_generate_ssh_script]