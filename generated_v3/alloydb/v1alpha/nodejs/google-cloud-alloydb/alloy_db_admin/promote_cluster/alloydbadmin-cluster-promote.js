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

// [START alloydb_v1alpha_alloydbadmin_promote_cluster]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Promotes a secondary AlloyDB cluster to a standalone primary cluster.
 *
 * @param {string} projectId - The Google Cloud project ID containing the secondary cluster.
 * @param {string} locationId - The Google Cloud region where the secondary cluster resides.
 * @param {string} clusterId - The ID of the secondary cluster to promote to a standalone cluster.
 */
async function promoteCluster(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      name,
    };

    const [operation] = await client.promoteCluster(request);
    const [cluster] = await operation.promise();

    console.log(`Cluster ID: ${cluster.name}`);
    if (cluster.displayName) {
      console.log(`Display Name: ${cluster.displayName}`);
    }
    if (cluster.createTime && cluster.createTime.seconds !== undefined) {
      const createDate = new Date(Number(cluster.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    console.log(`Cluster Type: ${cluster.clusterType}`);
    console.log(`State: ${cluster.state}`);
  } catch (err) {
    console.error(
      `error: promoteCluster failed for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { promoteCluster };
// [END alloydb_v1alpha_alloydbadmin_promote_cluster]