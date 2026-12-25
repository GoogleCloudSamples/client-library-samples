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

// [START workstations_v1beta_workstations_workstationcluster_delete]
'use strict';

const {WorkstationsClient} = require('@google-cloud/workstations').v1beta;

const client = new WorkstationsClient();

/**
 * Deletes a workstation cluster in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the workstation cluster is located.
 * @param {string} workstationClusterId - The ID of the workstation cluster to delete.
 */
async function deleteWorkstationCluster(projectId, locationId, workstationClusterId) {
  try {
    const name = client.workstationClusterPath(
      projectId,
      locationId,
      workstationClusterId
    );

    const [operation] = await client.deleteWorkstationCluster({name});
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name || name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    console.error(
      `error: failed to delete workstation cluster ${workstationClusterId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteWorkstationCluster };
// [END workstations_v1beta_workstations_workstationcluster_delete]