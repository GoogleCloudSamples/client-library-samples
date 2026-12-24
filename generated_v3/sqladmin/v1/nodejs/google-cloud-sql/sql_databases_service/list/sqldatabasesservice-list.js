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

// [START sqladmin_v1_sqldatabasesservice_list]
'use strict';

const {SqlDatabasesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlDatabasesServiceClient({fallback: 'rest'});

/**
 * Lists databases in a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the Cloud SQL instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    // Retrieve the list of databases for the specified instance
    const [response] = await client.list(request);
    const databases = response.items || [];

    console.log(`Found ${databases.length} database(s) in instance ${instanceId}:`);
    for (const database of databases) {
      console.log(`- ${database.name} (charset: ${database.charset}, collation: ${database.collation})`);
    }

    return databases;
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: instance ${instanceId} or project ${projectId} not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED || err.code === 403) {
      console.error(`error: permission denied accessing instance ${instanceId} in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: failed to list databases for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1_sqldatabasesservice_list]