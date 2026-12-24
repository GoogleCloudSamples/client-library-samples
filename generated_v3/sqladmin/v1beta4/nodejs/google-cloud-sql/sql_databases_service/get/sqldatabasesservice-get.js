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

// [START sqladmin_v1beta4_sqldatabasesservice_get]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql').v1beta4;

const client = new SqlDatabasesServiceClient({fallback: 'rest'});

/**
 * Use the get method
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (caller-chosen at instance creation, without the project ID).
 * @param {string} databaseId - The caller-chosen name of the database in the Cloud SQL instance.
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
    console.log(`Charset: ${database.charset}`);
    console.log(`Collation: ${database.collation}`);

    return database;
  } catch (err) {
    console.error(`error: failed to get database ${databaseId} in instance ${instanceId} (project ${projectId}): ${err.message}`);
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1beta4_sqldatabasesservice_get]