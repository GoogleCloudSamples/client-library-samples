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

// [START alloydb_v1_alloydbadmin_failover_instance]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Forces a failover for a highly available AlloyDB primary instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB instance is hosted.
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} instanceId - The ID of the primary AlloyDB instance to failover.
 */
async function failoverInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const name = client.instancePath(projectId, locationId, clusterId, instanceId);

    const [operation] = await client.failoverInstance({
      name,
    });
    const [response] = await operation.promise();

    const createDate =
      response.createTime && response.createTime.seconds
        ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
        : 'N/A';

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName || 'N/A'}`);
    console.log(`Creation Date: ${createDate}`);
    console.log(`Availability Type: ${response.availabilityType}`);
    console.log(`Instance Type: ${response.instanceType}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    const context = `projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance not found (${context}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Failover precondition failed (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to failover instance (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { failoverInstance };
// [END alloydb_v1_alloydbadmin_failover_instance]