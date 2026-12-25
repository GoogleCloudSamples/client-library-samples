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

// [START workstations_v1_workstations_workstation_update]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');

const client = new WorkstationsClient();

/**
 * Updates an existing workstation configuration attribute.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation resides (for example, "us-central1").
 * @param {string} workstationClusterId - The caller-chosen ID of the existing workstation cluster.
 * @param {string} workstationConfigId - The caller-chosen ID of the existing workstation configuration.
 * @param {string} workstationId - The caller-chosen ID of the workstation to update.
 */
async function updateWorkstation(projectId, locationId, workstationClusterId, workstationConfigId, workstationId) {
  try {
    const updateMask = {
      paths: ['display_name'],
    };

    const workstation = {
      name: `projects/${projectId}/locations/${locationId}/workstationClusters/${workstationClusterId}/workstationConfigs/${workstationConfigId}/workstations/${workstationId}`,
      displayName: 'Updated Workstation Display Name',
    };

    const [operation] = await client.updateWorkstation({
      workstation,
      updateMask,
    });

    const [response] = await operation.promise();

    console.log(`Updated workstation: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Workstation state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: updateWorkstation failed for projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}, workstationId=${workstationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateWorkstation };
// [END workstations_v1_workstations_workstation_update]