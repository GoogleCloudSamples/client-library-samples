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

// [START alloydb_v1beta_alloydbadmin_failover_instance]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Forces a failover for a highly available AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, us-central1).
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the instance.
 * @param {string} instanceId - The ID of the primary AlloyDB instance.
 */
async function failoverInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const name = client.instancePath(
      projectId,
      locationId,
      clusterId,
      instanceId
    );

    // FailoverInstance initiates a long-running operation.
    const [operation] = await client.failoverInstance({
      name,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Instance failover completed successfully: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to failover AlloyDB instance (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { failoverInstance };
// [END alloydb_v1beta_alloydbadmin_failover_instance]