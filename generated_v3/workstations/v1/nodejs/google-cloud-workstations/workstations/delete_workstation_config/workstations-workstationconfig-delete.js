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

// [START workstations_v1_workstations_workstationconfig_delete]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Deletes a workstation configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located (for example, 'us-central1').
 * @param {string} workstationClusterId - The caller-chosen identifier of the workstation cluster.
 * @param {string} workstationConfigId - The caller-chosen identifier of the workstation configuration to delete.
 */
async function deleteWorkstationConfig(projectId, locationId, workstationClusterId, workstationConfigId) {
  try {
    const name = client.workstationConfigPath(
      projectId,
      locationId,
      workstationClusterId,
      workstationConfigId
    );

    // DeleteWorkstationConfig initiates a long-running operation
    const [operation] = await client.deleteWorkstationConfig({name});
    console.log(`Waiting for operation ${operation.name} to complete...`);

    await operation.promise();
    console.log(`Deleted workstation configuration: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Workstation configuration not found (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Precondition failed; ensure all child workstations are deleted (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Operation failed with code ${err.code} (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteWorkstationConfig };
// [END workstations_v1_workstations_workstationconfig_delete]