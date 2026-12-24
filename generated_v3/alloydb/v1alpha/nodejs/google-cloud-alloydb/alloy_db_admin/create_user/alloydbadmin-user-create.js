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

// [START alloydb_v1alpha_alloydbadmin_user_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Creates a database user in an AlloyDB cluster.
 *
 * @param {string} userId - The ID and username of the database user to create (for example, 'example-user').
 * @param {string} projectId - The Google Cloud project ID hosting the AlloyDB cluster.
 * @param {string} locationId - The Google Cloud region of the AlloyDB cluster (for example, 'us-central1').
 * @param {string} clusterId - The ID of the AlloyDB cluster where the user is created.
 */
async function createUser(userId, projectId, locationId, clusterId) {
  try {
    const parent = client.clusterPath(projectId, locationId, clusterId);
    const user = {
      userType: 'ALLOYDB_BUILT_IN',
      password: 'example-password',
      databaseRoles: ['alloydbsuperuser'],
    };

    const request = {
      parent,
      userId,
      user,
    };

    const [response] = await client.createUser(request);
    console.log(`Created database user: ${response.name}`);
    console.log(`Database roles: ${(response.databaseRoles || []).join(', ')}`);
    console.log(`User type: ${response.userType}`);
  } catch (err) {
    console.error(
      `error: failed to create user ${userId} in cluster ${clusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createUser };
// [END alloydb_v1alpha_alloydbadmin_user_create]