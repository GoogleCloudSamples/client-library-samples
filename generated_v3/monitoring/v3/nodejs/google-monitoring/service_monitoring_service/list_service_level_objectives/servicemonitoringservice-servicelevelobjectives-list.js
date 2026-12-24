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

// [START monitoring_v3_servicemonitoringservice_servicelevelobjectives_list]
'use strict';

const {ServiceMonitoringServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new ServiceMonitoringServiceClient();

/**
 * Lists Service Level Objectives for a service.
 *
 * @param {string} serviceId - The ID of the Service (can be caller-specified or server-generated upon service creation).
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listServiceLevelObjectives(serviceId, projectId) {
  try {
    const parent = `projects/${projectId}/services/${serviceId}`;
    const request = {
      parent,
    };

    const [serviceLevelObjectives] = await client.listServiceLevelObjectives(request);

    for (const slo of serviceLevelObjectives) {
      console.log(`Service Level Objective: ${slo.name}`);
      console.log(`Display Name: ${slo.displayName}`);
      console.log(`Goal: ${slo.goal}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Service not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to list service level objectives: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listServiceLevelObjectives };
// [END monitoring_v3_servicemonitoringservice_servicelevelobjectives_list]