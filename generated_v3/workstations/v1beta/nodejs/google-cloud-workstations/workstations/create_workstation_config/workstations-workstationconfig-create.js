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

// [START workstations_v1beta_workstations_workstationconfig_create]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');

const client = new WorkstationsClient();

/**
 * Creates a workstation configuration in a workstation cluster.
 *
 * @param {string} workstationConfigId - The caller-specified identifier for the workstation configuration.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located.
 * @param {string} workstationClusterId - The identifier of the parent workstation cluster.
 */
async function createWorkstationConfig(workstationConfigId, projectId, locationId, workstationClusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/workstationClusters/${workstationClusterId}`;
    const gceInstance = {
      machineType: 'e2-standard-4',
    };
    const host = {
      gceInstance,
    };
    const workstationConfig = {
      host,
      idleTimeout: {
        seconds: 1200,
      },
    };

    const request = {
      parent,
      workstationConfigId,
      workstationConfig,
    };

    const [operation] = await client.createWorkstationConfig(request);
    const [response] = await operation.promise();

    console.log(`Created workstation configuration: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to create workstation configuration ${workstationConfigId} in cluster ${workstationClusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createWorkstationConfig };
// [END workstations_v1beta_workstations_workstationconfig_create]