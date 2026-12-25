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

// [START workstations_v1beta_workstations_workstationconfig_get]

const {WorkstationsClient} = require('@google-cloud/workstations');
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Use the getWorkstationConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located.
 * @param {string} workstationClusterId - The ID of the parent workstation cluster.
 * @param {string} workstationConfigId - The ID of the workstation configuration to retrieve.
 */
async function getWorkstationConfig(projectId, locationId, workstationClusterId, workstationConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/workstationClusters/${workstationClusterId}/workstationConfigs/${workstationConfigId}`;

    const [workstationConfig] = await client.getWorkstationConfig({
      name,
    });

    console.log(`Retrieved workstation configuration: ${workstationConfig.name}`);
    return workstationConfig;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the workstation configuration exists and the provided IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetWorkstationConfig request failed for workstation configuration ${workstationConfigId} in cluster ${workstationClusterId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END workstations_v1beta_workstations_workstationconfig_get]

module.exports = { getWorkstationConfig };