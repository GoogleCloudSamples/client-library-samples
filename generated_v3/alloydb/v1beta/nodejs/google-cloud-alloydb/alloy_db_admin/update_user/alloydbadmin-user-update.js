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

// [START alloydb_v1beta_alloydbadmin_user_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Updates the database roles of an AlloyDB user.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} userId - The ID or database username of the AlloyDB user to update.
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

    const [response] = await client.updateUser({
      user,
      updateMask,
    });

    console.log(`Updated user: ${response.name}`);
    console.log(`Database roles: ${(response.databaseRoles || []).join(', ')}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: User not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, user=${userId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, cluster=${clusterId}, user=${userId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update user (project=${projectId}, location=${locationId}, cluster=${clusterId}, user=${userId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateUser };
// [END alloydb_v1beta_alloydbadmin_user_update]