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

// [START alloydb_v1beta_alloydbadmin_database_create]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Creates a new database in an AlloyDB cluster.
 *
 * @param {string} databaseId - The ID of the database to create (for example, 'example_database').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the AlloyDB cluster.
 * @param {string} clusterId - The ID of the parent AlloyDB cluster.
 */
async function createDatabase(databaseId, projectId, locationId, clusterId) {
  try {
    const parent = client.clusterPath(projectId, locationId, clusterId);
    const database = {
      charset: 'UTF8',
    };

    const request = {
      parent,
      databaseId,
      database,
    };

    const [response] = await client.createDatabase(request);
    console.log(`Created database: ${response.name}`);
    console.log(`Charset: ${response.charset}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Database ${databaseId} already exists in project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Parent cluster not found for project=${projectId}, location=${locationId}, cluster=${clusterId}, database=${databaseId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument for project=${projectId}, location=${locationId}, cluster=${clusterId}, database=${databaseId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to create database ${databaseId} in project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createDatabase };
// [END alloydb_v1beta_alloydbadmin_database_create]