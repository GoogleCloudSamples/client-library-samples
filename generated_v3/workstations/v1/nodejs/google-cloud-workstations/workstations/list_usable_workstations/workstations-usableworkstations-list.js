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

// [START workstations_v1_workstations_usableworkstations_list]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations');
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Use the listUsableWorkstations method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation resources reside.
 * @param {string} workstationClusterId - The ID of the workstation cluster.
 * @param {string} workstationConfigId - The ID of the workstation configuration.
 */
async function listUsableWorkstations(projectId, locationId, workstationClusterId, workstationConfigId) {
  try {
    const parent = client.workstationConfigPath(
      projectId,
      locationId,
      workstationClusterId,
      workstationConfigId
    );

    const request = {
      parent,
    };

    const [workstations] = await client.listUsableWorkstations(request);

    for (const workstation of workstations) {
      console.log(`Workstation: ${workstation.name}`);
      console.log(`State: ${workstation.state}`);
      console.log(`Host: ${workstation.host}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}): ${err.message}`);
    } else {
      console.error(`error: API error (projectId=${projectId}, locationId=${locationId}, workstationClusterId=${workstationClusterId}, workstationConfigId=${workstationConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listUsableWorkstations };
// [END workstations_v1_workstations_usableworkstations_list]