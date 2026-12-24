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

// [START alloydb_v1_alloydbadmin_user_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Update the database roles for an AlloyDB user.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the AlloyDB cluster. This is caller-chosen at cluster creation or retrieved from existing clusters.
 * @param {string} userId - The ID (username) of the database user to update. This is caller-chosen at user creation or retrieved from an existing user.
 */
async function updateUser(projectId, locationId, clusterId, userId) {
  try {
    const user = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/users/${userId}`,
      databaseRoles: ['alloydbsuperuser'],
    };
    const updateMask = {
      paths: ['database_roles'],
    };

    const request = {
      user,
      updateMask,
    };

    const [response] = await client.updateUser(request);
    console.log(`Updated user: ${response.name}`);
    console.log(`Database roles: ${JSON.stringify(response.databaseRoles)}`);
    console.log(`User type: ${response.userType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: User not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    } else {
      console.error(`error: AlloyDB API error (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateUser };
// [END alloydb_v1_alloydbadmin_user_update]