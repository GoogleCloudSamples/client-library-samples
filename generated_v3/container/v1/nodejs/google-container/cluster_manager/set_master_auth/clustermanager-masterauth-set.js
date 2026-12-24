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

// [START container_v1_clustermanager_set_master_auth]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Disables HTTP basic authentication for a GKE cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone) where the cluster resides.
 * @param {string} clusterId - The ID or name of the cluster.
 */
async function setMasterAuth(projectId, locationId, clusterId) {
  try {
    // Set an empty username to disable basic authentication (removed in GKE 1.19+)
    const update = {
      username: '',
    };
    const action = 'SET_USERNAME';
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      name,
      action,
      update,
    };

    const [operation] = await client.setMasterAuth(request);
    console.log(`SetMasterAuth operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster resource was not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Operation failed precondition (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setMasterAuth };
// [END container_v1_clustermanager_set_master_auth]