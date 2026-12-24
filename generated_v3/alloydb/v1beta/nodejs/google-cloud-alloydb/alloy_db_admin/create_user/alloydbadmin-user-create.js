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

// [START alloydb_v1beta_alloydbadmin_user_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates a database user in an AlloyDB cluster.
 *
 * @param {string} userId - Caller-chosen identifier for the database user.
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region where the cluster resides.
 * @param {string} clusterId - Identifier of the target AlloyDB cluster.
 */
async function createUser(userId, projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const user = {
      userType: 'ALLOYDB_BUILT_IN',
      password: 'ChangeMe123!',
    };

    const request = {
      parent,
      userId,
      user,
    };

    const [response] = await client.createUser(request);
    console.log(`Created database user: ${response.name}`);
    console.log(`User type: ${response.userType}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Database user already exists (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Parent cluster not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Cluster is not in a ready state (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    } else {
      console.error(`error: Failed to create database user (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, userId=${userId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createUser };
// [END alloydb_v1beta_alloydbadmin_user_create]