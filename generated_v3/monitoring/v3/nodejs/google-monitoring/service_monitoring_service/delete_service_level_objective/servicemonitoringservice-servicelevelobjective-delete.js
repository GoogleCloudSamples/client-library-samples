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

// [START monitoring_v3_servicemonitoringservice_servicelevelobjective_delete]
'use strict';

const {ServiceMonitoringServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new ServiceMonitoringServiceClient();

/**
 * Deletes a ServiceLevelObjective from a Cloud Monitoring service.
 *
 * @param {string} serviceId - The ID of the parent Service containing the ServiceLevelObjective.
 * @param {string} serviceLevelObjectiveId - The ID of the ServiceLevelObjective to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteServiceLevelObjective(serviceId, serviceLevelObjectiveId, projectId) {
  try {
    const name = `projects/${projectId}/services/${serviceId}/serviceLevelObjectives/${serviceLevelObjectiveId}`;
    const request = {
      name,
    };

    await client.deleteServiceLevelObjective(request);
    console.log(`Deleted Service Level Objective: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Service Level Objective not found (project=${projectId}, service=${serviceId}, slo=${serviceLevelObjectiveId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while deleting Service Level Objective (project=${projectId}, service=${serviceId}, slo=${serviceLevelObjectiveId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete Service Level Objective (project=${projectId}, service=${serviceId}, slo=${serviceLevelObjectiveId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteServiceLevelObjective };
// [END monitoring_v3_servicemonitoringservice_servicelevelobjective_delete]