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

// [START alloydb_v1alpha_alloydbadmin_database_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Creates a database in an AlloyDB cluster.
 *
 * @param {string} databaseId - The ID of the database to create.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the cluster.
 * @param {string} clusterId - The ID of the parent AlloyDB cluster.
 */
async function createDatabase(databaseId, projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const database = {
      charset: 'UTF8',
      collation: 'C',
    };

    const request = {
      parent,
      databaseId,
      database,
    };

    const [response] = await client.createDatabase(request);
    console.log(`Database created: ${response.name}`);
    console.log(`Charset: ${response.charset}`);
    console.log(`Collation: ${response.collation}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Database ${databaseId} already exists in projects/${projectId}/locations/${locationId}/clusters/${clusterId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster ${clusterId} not found in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create database ${databaseId} in projects/${projectId}/locations/${locationId}/clusters/${clusterId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDatabase };
// [END alloydb_v1alpha_alloydbadmin_database_create]