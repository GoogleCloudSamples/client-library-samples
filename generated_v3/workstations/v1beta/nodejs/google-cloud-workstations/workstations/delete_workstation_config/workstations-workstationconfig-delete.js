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

// [START workstations_v1beta_workstations_workstationconfig_delete]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Deletes an existing workstation configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located.
 * @param {string} workstationClusterId - The ID of the parent workstation cluster.
 * @param {string} workstationConfigId - The ID of the workstation configuration to delete.
 */
async function deleteWorkstationConfig(projectId, locationId, workstationClusterId, workstationConfigId) {
  try {
    const name = client.workstationConfigPath(
      projectId,
      locationId,
      workstationClusterId,
      workstationConfigId
    );

    const [operation] = await client.deleteWorkstationConfig({name});
    console.log(`Waiting for operation to complete: ${operation.name}`);

    const [response] = await operation.promise();
    console.log(`Deleted workstation configuration: ${response.name || name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: workstation configuration not found (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete workstation configuration (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteWorkstationConfig };
// [END workstations_v1beta_workstations_workstationconfig_delete]