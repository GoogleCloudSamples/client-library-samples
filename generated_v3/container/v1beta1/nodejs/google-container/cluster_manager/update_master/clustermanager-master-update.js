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

// [START container_v1beta1_clustermanager_master_update]
'use strict';

const {v1beta1} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.ClusterManagerClient();

/**
 * Updates the master Kubernetes version for a GKE cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone where the GKE cluster is located.
 * @param {string} clusterId - The caller-chosen name of the GKE cluster to update.
 * @param {string} masterVersion - The Kubernetes version to change the master to. Accepts explicit GKE versions or version aliases (for example, 'latest' for the highest available version, '-' for the default version).
 */
async function updateMaster(projectId, locationId, clusterId, masterVersion) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
      masterVersion,
    };

    const [operation] = await client.updateMaster(request);
    console.log(`Master update operation initiated: ${operation.name}`);
    console.log(`Current operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster or location not found for projects/${projectId}/locations/${locationId}/clusters/${clusterId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: cluster projects/${projectId}/locations/${locationId}/clusters/${clusterId} is not in a valid state for master update: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid master version '${masterVersion}' for projects/${projectId}/locations/${locationId}/clusters/${clusterId}: ${err.message}`);
    } else {
      console.error(`error: failed to update master for projects/${projectId}/locations/${locationId}/clusters/${clusterId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateMaster };
// [END container_v1beta1_clustermanager_master_update]