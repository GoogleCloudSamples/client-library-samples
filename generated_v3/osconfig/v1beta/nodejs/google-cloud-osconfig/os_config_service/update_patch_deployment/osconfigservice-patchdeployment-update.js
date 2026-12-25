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

// [START osconfig_v1beta_osconfigservice_patchdeployment_update]

const {OsConfigServiceClient} = require('@google-cloud/os-config');
const {status} = require('@grpc/grpc-js');

const client = new OsConfigServiceClient();

/**
 * Updates an existing patch deployment.
 *
 * @param {string} projectId - The Google Cloud project ID where the patch deployment resides.
 * @param {string} patchDeploymentId - The caller-specified identifier of the existing patch deployment to update.
 */
async function updatePatchDeployment(projectId, patchDeploymentId) {
  try {
    const recurringSchedule = {
      timeZone: {id: 'America/New_York'},
      timeOfDay: {hours: 0, minutes: 0},
      frequency: 'WEEKLY',
      weekly: {dayOfWeek: 'TUESDAY'},
    };
    const patchDeployment = {
      name: `projects/${projectId}/patchDeployments/${patchDeploymentId}`,
      description: 'Updated weekly patch deployment schedule',
      instanceFilter: {all: true},
      recurringSchedule,
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      patchDeployment,
      updateMask,
    };

    const [response] = await client.updatePatchDeployment(request);
    console.log(`Updated patch deployment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the patch deployment exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdatePatchDeployment failed for patch deployment ${patchDeploymentId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END osconfig_v1beta_osconfigservice_patchdeployment_update]

module.exports = {updatePatchDeployment};