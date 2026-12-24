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

// [START alloydb_v1_alloydbadmin_execute_sql]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Executes a SQL statement on an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the AlloyDB instance.
 * @param {string} clusterId - The ID of the AlloyDB cluster containing the instance.
 * @param {string} instanceId - The ID of the AlloyDB instance on which to execute the SQL statement.
 * @param {string} user - The database user used to execute the SQL statement.
 * @param {string} password - The password for the database user.
 * @param {string} database - The name of the database on which to execute the SQL query.
 */
async function executeSql(projectId, locationId, clusterId, instanceId, user, password, database) {
  try {
    const instance = client.instancePath(
      projectId,
      locationId,
      clusterId,
      instanceId
    );
    const sqlStatement = 'SELECT 1;';

    const request = {
      instance,
      database,
      user,
      password,
      sqlStatement,
    };

    const [response] = await client.executeSql(request);
    console.log('SQL statement executed successfully.');
    if (response.sqlResult) {
      console.log('Execution result:', JSON.stringify(response.sqlResult));
    }
    if (response.errorMessage) {
      console.error('SQL execution message:', response.errorMessage);
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for instance ${projectId}/${locationId}/${clusterId}/${instanceId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for instance ${projectId}/${locationId}/${clusterId}/${instanceId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for instance ${projectId}/${locationId}/${clusterId}/${instanceId}: ${err.message}`);
    } else {
      console.error(`error: API error executing SQL on instance ${projectId}/${locationId}/${clusterId}/${instanceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { executeSql };
// [END alloydb_v1_alloydbadmin_execute_sql]