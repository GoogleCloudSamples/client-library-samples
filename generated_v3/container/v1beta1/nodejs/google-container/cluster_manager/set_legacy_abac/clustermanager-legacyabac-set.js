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

// [START container_v1beta1_clustermanager_set_legacy_abac]
'use strict';

const {v1beta1} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.ClusterManagerClient();

/**
 * Sets the legacy ABAC configuration for a Google Kubernetes Engine cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone where the cluster is located.
 * @param {string} clusterId - The ID/name of the GKE cluster.
 */
async function setLegacyAbac(projectId, locationId, clusterId) {
  try {
    // Disable legacy ABAC in favor of Role-Based Access Control (RBAC)
    const enabled = false;
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      name,
      enabled,
    };

    const [operation] = await client.setLegacyAbac(request);
    console.log(`SetLegacyAbac operation initiated: ${operation.name}`);

    const operationName = operation.name.startsWith('projects/')
      ? operation.name
      : `projects/${projectId}/locations/${locationId}/operations/${operation.name}`;

    // Poll until the long-running operation completes
    let currentOperation = operation;
    while (currentOperation.status !== 'DONE' && currentOperation.status !== 'ABORTING') {
      await new Promise(resolve => setTimeout(resolve, 5000));
      const [updatedOperation] = await client.getOperation({
        name: operationName,
      });
      currentOperation = updatedOperation;
    }

    if (currentOperation.error) {
      throw new Error(
        `SetLegacyAbac operation failed: ${currentOperation.error.message || currentOperation.statusMessage || JSON.stringify(currentOperation.error)}`
      );
    }

    if (currentOperation.status !== 'DONE') {
      throw new Error(`SetLegacyAbac operation ended with status: ${currentOperation.status}`);
    }

    console.log(`Legacy ABAC configuration set to ${enabled} for cluster: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster or operation not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Operation precondition failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error (${err.code}) (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: Failed to configure legacy ABAC (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setLegacyAbac };
// [END container_v1beta1_clustermanager_set_legacy_abac]