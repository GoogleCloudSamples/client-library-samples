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

// [START alloydb_v1_alloydbadmin_restart_instance]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Restarts an AlloyDB instance and waits for the operation to complete.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance reside (for example, "us-central1").
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the instance.
 * @param {string} instanceId - The ID of the AlloyDB instance to restart.
 */
async function restartInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

    const request = {
      name,
    };

    // Initiate the restart instance operation.
    const [operation] = await client.restartInstance(request);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Instance restarted successfully: ${response.name}`);
    console.log(`Instance state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: Failed to restart instance ${instanceId} in cluster ${clusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { restartInstance };
// [END alloydb_v1_alloydbadmin_restart_instance]