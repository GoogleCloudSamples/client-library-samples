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

// [START sqladmin_v1_sqldatabasesservice_delete]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql');

const client = new SqlDatabasesServiceClient({fallback: true});

/**
 * Deletes a database from a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the Cloud SQL instance.
 * @param {string} instanceId - Database instance ID. Does not include the project ID.
 * @param {string} databaseId - Name of the database to delete from the instance.
 */
async function deleteDatabase(projectId, instanceId, databaseId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      database: databaseId,
    };

    const [operation] = await client.delete(request);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Operation Status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to delete database ${databaseId} in instance ${instanceId} (project ${projectId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {
  deleteDatabase,
  delete: deleteDatabase,
};
// [END sqladmin_v1_sqldatabasesservice_delete]