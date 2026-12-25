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

// [START sqladmin_v1_sqldatabasesservice_patch]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql');

const client = new SqlDatabasesServiceClient({fallback: true});

/**
 * Updates a Cloud SQL database resource with patch semantics.
 *
 * @param {string} projectId - The Google Cloud project ID that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL database instance ID, excluding the project ID.
 * @param {string} databaseId - The name of the database to update within the instance.
 */
async function patch(projectId, instanceId, databaseId) {
  try {
    // Construct the database resource with updated collation and character set attributes.
    const database = {
      charset: 'utf8mb4',
      collation: 'utf8mb4_unicode_ci',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      database: databaseId,
      body: database,
    };

    const [operation] = await client.patch(request);
    console.log(`Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(`error: failed to patch database (project=${projectId}, instance=${instanceId}, database=${databaseId}): ${err.message}`);
    throw err;
  }
}

module.exports = { patch };
// [END sqladmin_v1_sqldatabasesservice_patch]