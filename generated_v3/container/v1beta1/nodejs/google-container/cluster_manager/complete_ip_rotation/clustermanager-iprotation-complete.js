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

// [START container_v1beta1_clustermanager_complete_ip_rotation]
'use strict';

const {v1beta1} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.ClusterManagerClient();

/**
 * Completes an in-progress IP rotation on a Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the target GKE cluster.
 * @param {string} locationId - The compute zone or region where the cluster is located.
 * @param {string} clusterId - The identifier of the GKE cluster undergoing IP rotation.
 */
async function completeIpRotation(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
    };

    const [operation] = await client.completeIPRotation(request);

    console.log(`IP rotation completion initiated.`);
    console.log(`Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster not found (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: IP rotation cannot be completed in current state (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: failed to complete IP rotation (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { completeIpRotation };
// [END container_v1beta1_clustermanager_complete_ip_rotation]