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

// [START container_v1beta1_clustermanager_set_master_auth]
'use strict';

const {v1beta1} = require('@google-cloud/container');

const client = new v1beta1.ClusterManagerClient();

/**
 * Updates master authentication settings for a GKE cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Compute Engine zone or region in which the cluster resides.
 * @param {string} clusterId - The name of the cluster.
 */
async function setMasterAuth(projectId, locationId, clusterId) {
  try {
    // Disable basic authentication with an empty username (supported in GKE 1.19+)
    const update = {username: ''};
    const action = 'SET_USERNAME';

    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
      action,
      update,
    };

    const [operation] = await client.setMasterAuth(request);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Operation Start Time: ${operation.startTime}`);
    console.log(`Operation Status: ${operation.status}`);
    console.log(`Operation Type: ${operation.operationType}`);
  } catch (err) {
    console.error(
      `error: setMasterAuth failed for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId} (code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { setMasterAuth };
// [END container_v1beta1_clustermanager_set_master_auth]