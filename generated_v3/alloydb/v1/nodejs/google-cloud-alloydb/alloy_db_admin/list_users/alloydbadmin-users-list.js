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

// [START alloydb_v1_alloydbadmin_users_list]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Use the listUsers method to retrieve database users in an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region hosting the AlloyDB cluster (for example, `us-central1`).
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 */
async function listUsers(projectId, locationId, clusterId) {
  try {
    const parent = client.clusterPath(projectId, locationId, clusterId);

    const [users] = await client.listUsers({parent});

    for (const user of users) {
      console.log(`User: ${user.name}`);
      console.log(`Type: ${user.userType}`);
      if (user.databaseRoles && user.databaseRoles.length > 0) {
        console.log(`Roles: ${user.databaseRoles.join(', ')}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Cluster not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Service error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listUsers };
// [END alloydb_v1_alloydbadmin_users_list]