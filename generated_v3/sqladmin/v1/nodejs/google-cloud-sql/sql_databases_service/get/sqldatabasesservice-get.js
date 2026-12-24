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

// [START sqladmin_v1_sqldatabasesservice_get]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlDatabasesServiceClient({fallback: 'rest'});

/**
 * Use the get method
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 * @param {string} databaseId - The name of the database inside the Cloud SQL instance.
 */
async function get(projectId, instanceId, databaseId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      database: databaseId,
    };

    const [database] = await client.get(request);

    console.log(`Database name: ${database.name}`);
    console.log(`Instance: ${database.instance}`);
    console.log(`Charset: ${database.charset}`);
    console.log(`Collation: ${database.collation}`);

    return database;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Database not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to retrieve database: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1_sqldatabasesservice_get]