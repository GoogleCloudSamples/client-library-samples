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

// [START sqladmin_v1beta4_sqldatabasesservice_delete]
'use strict';

const {SqlDatabasesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlDatabasesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Deletes a database from a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. This does not include the project ID.
 * @param {string} databaseId - The name of the database to be deleted from the instance.
 */
async function deleteDatabase(projectId, instanceId, databaseId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      database: databaseId,
    };

    let [operation] = await client.delete(request);

    // Cloud SQL operations are asynchronous; poll until completion.
    while (operation.status !== 'DONE' && operation.status !== 3) {
      if (operation.error) {
        break;
      }
      await new Promise(resolve => setTimeout(resolve, 2000));
      [operation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (operation.error) {
      throw new Error(`Database deletion failed: ${JSON.stringify(operation.error)}`);
    }

    console.log(`Deleted database ${databaseId} from instance ${instanceId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Database not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to delete database: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {
  deleteDatabase,
  delete: deleteDatabase,
};
// [END sqladmin_v1beta4_sqldatabasesservice_delete]