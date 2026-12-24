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

// [START alloydb_v1_alloydbadmin_cluster_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Retrieves details of an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the cluster (for example, "us-central1").
 * @param {string} clusterId - The caller-chosen ID of the AlloyDB cluster, consisting of lowercase letters, numbers, and hyphens.
 */
async function getCluster(projectId, locationId, clusterId) {
  try {
    const name = client.clusterPath(projectId, locationId, clusterId);
    const request = {
      name,
    };

    const [cluster] = await client.getCluster(request);

    console.log(`Cluster retrieved: ${cluster.name}`);
    console.log(`Cluster type: ${cluster.clusterType}`);
    console.log(`Database engine version: ${cluster.databaseVersion}`);
    console.log(`State: ${cluster.state}`);
  } catch (err) {
    console.error(`error: failed to get AlloyDB cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { getCluster };
// [END alloydb_v1_alloydbadmin_cluster_get]