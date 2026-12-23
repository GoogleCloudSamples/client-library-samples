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

// [START alloydb_v1alpha_alloydbadmin_user_delete]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Deletes an AlloyDB database user from a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the AlloyDB cluster.
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} userId - The database user ID (username) to delete.
 */
async function deleteUser(projectId, locationId, clusterId, userId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/users/${userId}`;
  try {
    const request = {
      name,
    };

    await client.deleteUser(request);
    console.log(`Deleted database user: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete AlloyDB user ${userId} in cluster ${clusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteUser };
// [END alloydb_v1alpha_alloydbadmin_user_delete]