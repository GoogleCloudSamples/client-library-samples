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

// [START alloydb_v1_alloydbadmin_secondarycluster_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Creates a secondary AlloyDB cluster that replicates from a primary cluster.
 *
 * @param {string} clusterId - The identifier for the secondary cluster to create.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the secondary cluster (for example, 'us-east1').
 * @param {string} primaryClusterName - The full resource name of the source primary cluster, formatted as 'projects/{project}/locations/{region}/clusters/{cluster_id}'.
 */
async function createSecondaryCluster(clusterId, projectId, locationId, primaryClusterName) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const cluster = {
      secondaryConfig: {
        primaryClusterName,
      },
    };

    const request = {
      parent,
      clusterId,
      cluster,
    };

    const [operation] = await client.createSecondaryCluster(request);
    const [response] = await operation.promise();

    console.log(`Created secondary cluster: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to create secondary cluster ${clusterId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createSecondaryCluster };
// [END alloydb_v1_alloydbadmin_secondarycluster_create]