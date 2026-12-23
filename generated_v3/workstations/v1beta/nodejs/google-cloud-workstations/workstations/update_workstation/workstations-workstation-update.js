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

// [START workstations_v1beta_workstations_workstation_update]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Updates an existing workstation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation is located.
 * @param {string} workstationClusterId - The caller-chosen ID of the parent workstation cluster.
 * @param {string} workstationConfigId - The caller-chosen ID of the parent workstation configuration.
 * @param {string} workstationId - The caller-chosen ID of the workstation to update.
 */
async function updateWorkstation(projectId, locationId, workstationClusterId, workstationConfigId, workstationId) {
  try {
    const updateMask = {
      paths: ['display_name'],
    };
    const workstation = {
      name: `projects/${projectId}/locations/${locationId}/workstationClusters/${workstationClusterId}/workstationConfigs/${workstationConfigId}/workstations/${workstationId}`,
      displayName: 'Updated Workstation',
    };

    const [operation] = await client.updateWorkstation({
      workstation,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Workstation ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`State: ${response.state}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found updating workstation (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}, workstationId=${workstationId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied updating workstation (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}, workstationId=${workstationId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to update workstation (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}, workstationId=${workstationId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateWorkstation };
// [END workstations_v1beta_workstations_workstation_update]