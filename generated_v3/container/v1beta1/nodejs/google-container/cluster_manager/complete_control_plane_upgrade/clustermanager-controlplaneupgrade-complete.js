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

// [START container_v1beta1_clustermanager_complete_control_plane_upgrade]
'use strict';

const {v1beta1} = require('@google-cloud/container');

const client = new v1beta1.ClusterManagerClient();

/**
 * Completes a two-step control plane upgrade for a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone).
 * @param {string} clusterId - The cluster identifier.
 */
async function completeControlPlaneUpgrade(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      name,
    };

    const [operation] = await client.completeControlPlaneUpgrade(request);

    console.log(`Control plane upgrade operation started: ${operation.name}`);
    console.log(`Location: ${operation.location}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to complete control plane upgrade (project_id=${projectId}, location_id=${locationId}, cluster_id=${clusterId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { completeControlPlaneUpgrade };
// [END container_v1beta1_clustermanager_complete_control_plane_upgrade]