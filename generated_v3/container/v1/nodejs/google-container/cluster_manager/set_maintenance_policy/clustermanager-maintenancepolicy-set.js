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

// [START container_v1_clustermanager_set_maintenance_policy]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Use the setMaintenancePolicy method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} zone - The Google Cloud zone where the service is located (for example, 'us-central1-c')
 * @param {string} clusterId - ID of the Cluster (for example, 'example-cluster-id')
 */
async function setMaintenancePolicy(projectId, zone, clusterId) {
  try {
    // Retrieve the existing cluster configuration to obtain the current resource version
    const [cluster] = await client.getCluster({
      projectId,
      zone,
      clusterId,
    });

    const existingResourceVersion = cluster.maintenancePolicy?.resourceVersion;

    const dailyMaintenanceWindow = {
      startTime: '03:00',
    };

    // Full replacement requires preserving the resource version to prevent race conditions
    const maintenancePolicy = {
      window: {
        dailyMaintenanceWindow,
      },
      resourceVersion: existingResourceVersion,
    };

    const request = {
      projectId,
      zone,
      clusterId,
      maintenancePolicy,
    };

    const [operation] = await client.setMaintenancePolicy(request);
    console.log(`Maintenance policy update initiated. Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Target cluster not found: ${clusterId}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Operation failed due to cluster precondition: ${err.message}`);
    } else if (err.code === status.ABORTED) {
      console.error(`Concurrent modification detected: ${err.message}`);
    } else {
      console.error(`Failed to set maintenance policy: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setMaintenancePolicy };
// [END container_v1_clustermanager_set_maintenance_policy]