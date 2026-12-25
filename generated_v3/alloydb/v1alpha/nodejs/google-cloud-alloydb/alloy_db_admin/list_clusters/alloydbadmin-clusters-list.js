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

// [START alloydb_v1alpha_alloydbadmin_clusters_list]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Lists AlloyDB clusters in a specified location or across all locations.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1') or '-' for all locations.
 */
async function listClusters(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [clusters] = await client.listClusters(request);

    for (const cluster of clusters) {
      console.log(`Cluster: ${cluster.name}`);
      console.log(`  State: ${cluster.state}`);
      console.log(`  Cluster type: ${cluster.clusterType}`);
      console.log(`  Database version: ${cluster.databaseVersion}`);
    }
  } catch (err) {
    console.error(`error: listing AlloyDB clusters in project=${projectId} location=${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { listClusters };
// [END alloydb_v1alpha_alloydbadmin_clusters_list]