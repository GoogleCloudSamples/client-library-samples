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

// [START workstations_v1_workstations_workstationcluster_delete]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations').v1;
const {status} = require('@grpc/grpc-js');

const client = new WorkstationsClient();

/**
 * Deletes a Cloud Workstations cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located.
 * @param {string} workstationClusterId - The ID of the workstation cluster to delete.
 */
async function deleteWorkstationCluster(projectId, locationId, workstationClusterId) {
  const name = client.workstationClusterPath(
    projectId,
    locationId,
    workstationClusterId
  );

  try {
    const [operation] = await client.deleteWorkstationCluster({name});
    // Wait for the long-running operation to complete.
    await operation.promise();
    console.log(`Deleted workstation cluster: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: workstation cluster not found (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed deleting workstation cluster (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete workstation cluster (project=${projectId}, location=${locationId}, cluster=${workstationClusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteWorkstationCluster };
// [END workstations_v1_workstations_workstationcluster_delete]