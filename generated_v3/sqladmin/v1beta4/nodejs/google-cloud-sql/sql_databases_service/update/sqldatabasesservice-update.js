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

// [START sqladmin_v1beta4_sqldatabasesservice_update]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql');

const client = new SqlDatabasesServiceClient({fallback: 'rest'});

/**
 * Updates a database in a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Database instance ID. This does not include the project ID.
 * @param {string} databaseId - Name of the database to be updated in the instance.
 */
async function update(projectId, instanceId, databaseId) {
  try {
    // Retrieve the existing database resource to preserve the etag and configuration
    const [existingDatabase] = await client.get({
      project: projectId,
      instance: instanceId,
      database: databaseId,
    });

    // Cloud SQL update performs a full replacement; modify desired fields on the fetched resource
    const databaseResource = {
      ...existingDatabase,
      charset: 'utf8mb4',
      collation: 'utf8mb4_unicode_ci',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      database: databaseId,
      body: databaseResource,
    };

    const [operation] = await client.update(request);
    console.log(`Database ID: ${databaseId}`);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Operation Status: ${operation.status}`);
    console.log(`Target Instance: ${instanceId}`);
  } catch (err) {
    console.error(
      `error: failed to update database ${databaseId} on instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { update };
// [END sqladmin_v1beta4_sqldatabasesservice_update]