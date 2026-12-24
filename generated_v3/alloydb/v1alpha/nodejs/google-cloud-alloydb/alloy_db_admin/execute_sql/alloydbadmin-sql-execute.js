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

// [START alloydb_v1alpha_alloydbadmin_execute_sql]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Executes a SQL statement on an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance reside.
 * @param {string} clusterId - The AlloyDB cluster ID.
 * @param {string} instanceId - The AlloyDB instance ID where the SQL statement executes.
 * @param {string} password - The password for the native database user.
 * @param {string} user - Database user used for executing the SQL (for example, 'postgres').
 * @param {string} database - Name of the database where the query executes (for example, 'postgres').
 */
async function executeSql(projectId, locationId, clusterId, instanceId, password, user, database) {
  try {
    const instance = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;
    const sqlStatement = 'SELECT 1;';

    const request = {
      instance,
      database,
      user,
      password,
      sqlStatement,
    };

    const [response] = await client.executeSql(request);
    console.log('SQL query executed successfully.');
    if (response.sqlResults) {
      for (const result of response.sqlResults) {
        console.log(`Execution result: ${JSON.stringify(result)}`);
      }
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT || err.code === status.NOT_FOUND || err.code === status.PERMISSION_DENIED || err.code === status.UNAUTHENTICATED) {
      console.error(`error: failed to execute SQL for project=${projectId} location=${locationId} cluster=${clusterId} instance=${instanceId} code=${err.code}: ${err.message}`);
    } else {
      console.error(`error: failed to execute SQL for project=${projectId} location=${locationId} cluster=${clusterId} instance=${instanceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { executeSql };
// [END alloydb_v1alpha_alloydbadmin_execute_sql]