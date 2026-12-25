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

// [START alloydb_v1_alloydbadmin_clusters_list]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Lists AlloyDB clusters in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the clusters reside (for example, 'us-central1').
 */
async function listClusters(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [clusters] = await client.listClusters(request);

    for (const cluster of clusters) {
      console.log(`Cluster name: ${cluster.name}`);
      console.log(`Cluster state: ${cluster.state}`);
      console.log(`Cluster type: ${cluster.clusterType}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId}, location=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: listing clusters failed for project=${projectId}, location=${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listClusters };
// [END alloydb_v1_alloydbadmin_clusters_list]