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

// [START container_v1_clustermanager_complete_control_plane_upgrade]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Completes the rollback-safe control plane upgrade for a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone) where the cluster resides.
 * @param {string} clusterId - The identifier of the cluster to complete the control plane upgrade on.
 */
async function completeControlPlaneUpgrade(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      name,
    };

    const [operation] = await client.completeControlPlaneUpgrade(request);
    console.log(`Control plane upgrade completion initiated for ${name}`);
    if (operation?.name) {
      console.log(`Operation name: ${operation.name}`);
    }
    if (operation?.status) {
      console.log(`Operation status: ${operation.status}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Cluster not found (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Cluster is not in a valid state to complete control plane upgrade (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to complete control plane upgrade (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { completeControlPlaneUpgrade };
// [END container_v1_clustermanager_complete_control_plane_upgrade]