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

// [START workstations_v1_workstations_workstationconfig_create]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Creates a workstation configuration within a workstation cluster.
 *
 * @param {string} workstationConfigId - The identifier for the workstation configuration.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the workstation cluster.
 * @param {string} workstationClusterId - The ID of the parent workstation cluster.
 */
async function createWorkstationConfig(workstationConfigId, projectId, locationId, workstationClusterId) {
  try {
    const parent = client.workstationClusterPath(
      projectId,
      locationId,
      workstationClusterId
    );

    const workstationConfig = {
      displayName: 'Example Workstation Configuration',
      idleTimeout: {
        seconds: 1200,
      },
      host: {
        gceInstance: {
          machineType: 'e2-standard-4',
        },
      },
    };

    // The creation process runs as a long-running operation
    const [operation] = await client.createWorkstationConfig({
      parent,
      workstationConfigId,
      workstationConfig,
    });

    const [response] = await operation.promise();
    console.log(`Created workstation configuration: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime) {
      console.log(`Creation Date: ${response.createTime.seconds}`);
    }
    if (response.idleTimeout) {
      console.log(`Idle Timeout: ${response.idleTimeout.seconds}s`);
    }
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Workstation configuration ${workstationConfigId} already exists in project ${projectId}, location ${locationId}, cluster ${workstationClusterId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to create workstation configuration ${workstationConfigId} in project ${projectId}, location ${locationId}, cluster ${workstationClusterId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createWorkstationConfig };
// [END workstations_v1_workstations_workstationconfig_create]