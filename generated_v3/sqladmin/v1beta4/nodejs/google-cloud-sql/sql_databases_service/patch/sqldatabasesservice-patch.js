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

// [START sqladmin_v1beta4_sqldatabasesservice_patch]
'use strict';

const {SqlDatabasesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlDatabasesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Partially updates a Cloud SQL database's character set and collation.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Database instance ID. This does not include the project ID.
 * @param {string} databaseId - Name of the database to be updated in the instance.
 */
async function patch(projectId, instanceId, databaseId) {
  try {
    const databaseResource = {
      name: databaseId,
      charset: 'utf8mb4',
      collation: 'utf8mb4_unicode_ci',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      database: databaseId,
      body: databaseResource,
    };

    const [operation] = await client.patch(request);
    console.log(`Patch operation initiated: ${operation.name}`);

    let currentOperation = operation;
    while (currentOperation.status !== 'DONE') {
      await new Promise(resolve => setTimeout(resolve, 2000));
      const [refreshedOperation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
      currentOperation = refreshedOperation;
    }

    if (currentOperation.error && currentOperation.error.errors && currentOperation.error.errors.length > 0) {
      const errorDetails = currentOperation.error.errors.map(e => `${e.code}: ${e.message}`).join('; ');
      throw new Error(`Patch operation failed: ${errorDetails}`);
    }

    console.log(`Database ${databaseId} updated. Status: ${currentOperation.status}`);
  } catch (err) {
    console.error(`error: failed to patch database ${databaseId} in instance ${instanceId} (project ${projectId}): ${err.message}`);
    throw err;
  }
}

module.exports = { patch };
// [END sqladmin_v1beta4_sqldatabasesservice_patch]