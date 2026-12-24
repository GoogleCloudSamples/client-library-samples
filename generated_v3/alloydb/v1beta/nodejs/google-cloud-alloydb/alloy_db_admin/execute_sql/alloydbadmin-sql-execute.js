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

// [START alloydb_v1beta_alloydbadmin_execute_sql]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Executes a SQL statement on an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The caller-chosen ID of the AlloyDB cluster.
 * @param {string} instanceId - The caller-chosen ID of the AlloyDB instance.
 * @param {string} password - The password for the database native user.
 * @param {string} database - The name of the database where the query executes (for example, 'postgres').
 * @param {string} user - The database user used to execute the SQL query (for example, 'postgres').
 */
async function executeSql(projectId, locationId, clusterId, instanceId, password, database, user) {
  try {
    const sqlStatement = 'SELECT 1;';
    const instance = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;

    const request = {
      instance,
      database,
      user,
      password,
      sqlStatement,
    };

    const [response] = await client.executeSql(request);
    console.log('SQL statement executed successfully.');
    console.log(`Results: ${JSON.stringify(response.sqlResults)}`);
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied executing SQL (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found executing SQL (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed executing SQL (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: executeSql failed (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}, code=${err.code || 'unknown'}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { executeSql };
// [END alloydb_v1beta_alloydbadmin_execute_sql]