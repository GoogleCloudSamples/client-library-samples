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

// [START alloydb_v1alpha_alloydbadmin_user_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Retrieves details of an AlloyDB user.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster is located (for example, "us-central1").
 * @param {string} clusterId - The ID of the AlloyDB cluster.
 * @param {string} userId - The ID of the database user to retrieve (for example, "postgres").
 */
async function getUser(projectId, locationId, clusterId, userId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/users/${userId}`;
    const [user] = await client.getUser({name});

    console.log(`Retrieved user: ${user.name}`);
    console.log(`User type: ${user.userType}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve user ${userId} in cluster ${clusterId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getUser };
// [END alloydb_v1alpha_alloydbadmin_user_get]