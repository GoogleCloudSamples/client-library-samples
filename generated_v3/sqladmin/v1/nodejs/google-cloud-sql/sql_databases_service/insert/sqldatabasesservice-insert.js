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

// [START sqladmin_v1_sqldatabasesservice_insert]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql');

const client = new SqlDatabasesServiceClient({fallback: true});

/**
 * Creates a database in a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 */
async function insert(projectId, instanceId) {
  try {
    const database = {
      name: 'example_database',
      project: projectId,
      instance: instanceId,
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body: database,
    };

    const [operation] = await client.insert(request);
    console.log(`Database insertion initiated. Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: Failed to insert database in project=${projectId}, instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1_sqldatabasesservice_insert]