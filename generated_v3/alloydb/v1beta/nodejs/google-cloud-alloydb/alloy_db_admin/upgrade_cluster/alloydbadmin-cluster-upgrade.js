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

// [START alloydb_v1beta_alloydbadmin_upgrade_cluster]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Upgrades an AlloyDB cluster to a newer major PostgreSQL version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the existing AlloyDB cluster to upgrade.
 */
async function upgradeCluster(projectId, locationId, clusterId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
  const version = 'POSTGRES_15';

  try {
    const request = {
      name,
      version,
    };

    // Initiate the long-running operation to upgrade the cluster
    const [operation] = await client.upgradeCluster(request);
    console.log(`Cluster ID: ${clusterId}`);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Target Version: ${version}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: API operation failed (code ${err.code}) for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    } else {
      console.error(`error: Upgrade failed for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { upgradeCluster };
// [END alloydb_v1beta_alloydbadmin_upgrade_cluster]