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

// [START alloydb_v1alpha_alloydbadmin_instance_delete]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Deletes an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, us-central1).
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} instanceId - The ID of the AlloyDB instance to delete.
 */
async function deleteInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const name = client.instancePath(projectId, locationId, clusterId, instanceId);

    const request = {
      name,
    };

    const [operation] = await client.deleteInstance(request);
    await operation.promise();

    console.log(`Deleted instance: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete instance (project_id=${projectId}, location=${locationId}, cluster_id=${clusterId}, instance_id=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteInstance };
// [END alloydb_v1alpha_alloydbadmin_instance_delete]