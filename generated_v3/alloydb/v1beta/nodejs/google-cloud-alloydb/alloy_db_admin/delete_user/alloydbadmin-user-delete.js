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

// [START alloydb_v1beta_alloydbadmin_user_delete]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Deletes a user from an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} userId - The database username of the user to delete.
 */
async function deleteUser(projectId, locationId, clusterId, userId) {
  try {
    const name = client.userPath(projectId, locationId, clusterId, userId);
    const request = {
      name,
    };

    await client.deleteUser(request);
    console.log(`Deleted database user: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: user not found (${userId} in cluster ${clusterId}, ${projectId}/${locationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting user (${userId} in cluster ${clusterId}, ${projectId}/${locationId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete user (${userId} in cluster ${clusterId}, ${projectId}/${locationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteUser };
// [END alloydb_v1beta_alloydbadmin_user_delete]