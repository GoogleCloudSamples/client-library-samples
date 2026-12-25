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

// [START workstations_v1beta_workstations_stop_workstation]
'use strict';

const {v1beta} = require('@google-cloud/workstations');

const client = new v1beta.WorkstationsClient();

/**
 * Stops a running or starting Cloud Workstations instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located (for example, 'us-central1').
 * @param {string} workstationClusterId - The ID of the workstation cluster.
 * @param {string} workstationConfigId - The ID of the workstation configuration.
 * @param {string} workstationId - The ID of the workstation to stop.
 */
async function stopWorkstation(projectId, locationId, workstationClusterId, workstationConfigId, workstationId) {
  try {
    const name = client.workstationPath(
      projectId,
      locationId,
      workstationClusterId,
      workstationConfigId,
      workstationId
    );

    // Initiate the long-running operation to stop the workstation.
    const [operation] = await client.stopWorkstation({name});

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`State: ${response.state}`);
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    console.error(
      `error: failed to stop workstation (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}, config=${workstationConfigId}, workstation=${workstationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { stopWorkstation };
// [END workstations_v1beta_workstations_stop_workstation]