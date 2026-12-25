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

// [START alloydb_v1alpha_alloydbadmin_upgrade_cluster]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Upgrades an existing AlloyDB cluster to a newer PostgreSQL major version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster is located.
 * @param {string} clusterId - The ID of the existing AlloyDB cluster to upgrade.
 */
async function upgradeCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const version = 'POSTGRES_15';

    const request = {
      name,
      version,
    };

    // Initiate the long-running operation to upgrade the cluster
    const [operation] = await client.upgradeCluster(request);

    // Wait for the upgrade operation to complete
    const [response] = await operation.promise();

    console.log(`Cluster upgraded: ${name}`);
    if (response && response.message) {
      console.log(`Message: ${response.message}`);
    }
    if (response && response.status) {
      console.log(`Status: ${response.status}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Cluster not found for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Cluster upgrade precondition failed for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to upgrade cluster for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { upgradeCluster };
// [END alloydb_v1alpha_alloydbadmin_upgrade_cluster]