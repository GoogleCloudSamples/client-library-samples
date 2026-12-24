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

// [START alloydb_v1beta_alloydbadmin_users_list]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Lists the users in an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen ID of the AlloyDB cluster.
 */
async function listUsers(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      parent,
    };

    const [users] = await client.listUsers(request);

    if (!users || users.length === 0) {
      console.log('No users found in the specified cluster.');
      return;
    }

    for (const user of users) {
      console.log(`User name: ${user.name}`);
      console.log(`User type: ${user.userType}`);
      if (user.databaseRoles && user.databaseRoles.length > 0) {
        console.log(`Database roles: ${user.databaseRoles.join(', ')}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: AlloyDB cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied listing AlloyDB users (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to list AlloyDB users (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listUsers };
// [END alloydb_v1beta_alloydbadmin_users_list]