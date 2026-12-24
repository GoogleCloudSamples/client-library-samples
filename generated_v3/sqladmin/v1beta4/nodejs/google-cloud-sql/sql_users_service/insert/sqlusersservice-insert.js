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

// [START sqladmin_v1beta4_sqlusersservice_insert]
'use strict';

const {SqlOperationsServiceClient, SqlUsersServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlUsersServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Creates a new user in a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Database instance ID. This does not include the project ID.
 */
async function insert(projectId, instanceId) {
  try {
    const user = {
      name: 'example-user',
      password: 'Password123!',
      host: '%',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body: user,
    };

    const [operation] = await client.insert(request);
    console.log(`Insert operation initiated: ${operation.name}`);

    let currentOperation = operation;
    while (currentOperation.status !== 'DONE') {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [currentOperation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (
      currentOperation.error &&
      currentOperation.error.errors &&
      currentOperation.error.errors.length > 0
    ) {
      throw new Error(
        currentOperation.error.errors.map(e => e.message).join('; ')
      );
    }

    console.log(`User created successfully: ${user.name}`);
    console.log(`Operation status: ${currentOperation.status}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Database user already exists (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance or project not found (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API operation failed with status code ${err.code} (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1beta4_sqlusersservice_insert]