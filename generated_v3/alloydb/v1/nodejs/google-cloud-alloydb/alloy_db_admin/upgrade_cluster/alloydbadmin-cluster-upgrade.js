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

// [START alloydb_v1_alloydbadmin_upgrade_cluster]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Upgrades an AlloyDB cluster to PostgreSQL 15.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster to upgrade.
 */
async function upgradeCluster(projectId, locationId, clusterId) {
  try {
    const version = 'POSTGRES_15';
    const name = client.clusterPath(projectId, locationId, clusterId);

    const request = {
      name,
      version,
    };

    // Initiates the long-running cluster upgrade operation.
    const [operation] = await client.upgradeCluster(request);

    // Awaits completion of the long-running operation.
    const [response] = await operation.promise();

    const details =
      response.clusterUpgradeDetails && response.clusterUpgradeDetails[0];
    if (details) {
      console.log(`Cluster upgraded: ${details.name}`);
      console.log(`Database version: ${details.databaseVersion}`);
      console.log(`Upgrade status: ${details.upgradeStatus}`);
    } else {
      console.log(`Cluster upgrade status: ${response.status}`);
      if (response.message) {
        console.log(`Message: ${response.message}`);
      }
    }
  } catch (err) {
    console.error(
      `error: failed to upgrade cluster ${clusterId} in project ${projectId}, location ${locationId} (code ${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { upgradeCluster };
// [END alloydb_v1_alloydbadmin_upgrade_cluster]