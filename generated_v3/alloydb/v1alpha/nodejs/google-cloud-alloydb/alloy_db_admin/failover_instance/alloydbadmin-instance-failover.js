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

// [START alloydb_v1alpha_alloydbadmin_failover_instance]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Trigger failover on a primary highly available AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB instance resides (for example, 'us-central1').
 * @param {string} clusterId - The identifier of the AlloyDB cluster.
 * @param {string} instanceId - The identifier of the primary highly available AlloyDB instance to fail over.
 */
async function failoverInstance(projectId, locationId, clusterId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

  try {
    const request = {
      name,
    };

    // Initiate the failover operation on the primary HA instance
    const [operation] = await client.failoverInstance(request);
    console.log(`Failover initiated. Operation name: ${operation.name}`);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log(`Failover completed successfully for instance: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: failoverInstance instance not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: failoverInstance precondition failed (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failoverInstance failed (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { failoverInstance };
// [END alloydb_v1alpha_alloydbadmin_failover_instance]