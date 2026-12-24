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

// [START alloydb_v1alpha_alloydbadmin_user_update]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Updates an AlloyDB database user's roles.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the database user.
 * @param {string} userId - The database username of the user to update.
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
    console.log(`User type: ${response.userType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found for project=${projectId}, location=${locationId}, cluster=${clusterId}, user=${userId}: ${err.message}`,
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument for project=${projectId}, location=${locationId}, cluster=${clusterId}, user=${userId}: ${err.message}`,
      );
    } else {
      console.error(
        `error: failed to update user for project=${projectId}, location=${locationId}, cluster=${clusterId}, user=${userId}: ${err.message}`,
      );
    }
    throw err;
  }
}

module.exports = { updateUser };
// [END alloydb_v1alpha_alloydbadmin_user_update]