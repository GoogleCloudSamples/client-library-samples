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

// [START container_v1_clustermanager_set_labels]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Sets resource labels on a GKE cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone of the cluster.
 * @param {string} clusterId - The ID of the target cluster.
 */
async function setLabels(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    // Retrieve the cluster to obtain the current label fingerprint required for full-replacement update.
    const [cluster] = await client.getCluster({name});
    const labelFingerprint = cluster.labelFingerprint;

    const resourceLabels = {
      environment: 'test',
      team: 'devops',
    };

    const request = {
      name,
      resourceLabels,
      labelFingerprint,
    };

    const [operation] = await client.setLabels(request);
    console.log(`Operation started: ${operation.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Cluster not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed: ${err.message}`);
    } else {
      console.error(`Failed to set labels: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setLabels };
// [END container_v1_clustermanager_set_labels]