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

// [START alloydb_v1alpha_alloydbadmin_secondarycluster_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates an AlloyDB secondary cluster in a specified region.
 *
 * @param {string} clusterId - The ID of the secondary cluster to create (for example, 'example-secondary-cluster').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the secondary cluster is created (for example, 'us-east1').
 * @param {string} primaryClusterName - The full resource name of the source primary cluster to replicate from, in the format 'projects/{project}/locations/{region}/clusters/{cluster_id}'.
 */
async function createSecondaryCluster(clusterId, projectId, locationId, primaryClusterName) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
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

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName || 'N/A'}`);
    console.log(`Creation Date: ${response.createTime ? new Date(Number(response.createTime.seconds) * 1000).toISOString() : 'N/A'}`);
    console.log(`Cluster Type: ${response.clusterType}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: cluster already exists (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: primary cluster or location not found (projectId=${projectId}, locationId=${locationId}, primaryClusterName=${primaryClusterName}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    } else {
      console.error(`error: failed to create secondary cluster (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createSecondaryCluster };
// [END alloydb_v1alpha_alloydbadmin_secondarycluster_create]