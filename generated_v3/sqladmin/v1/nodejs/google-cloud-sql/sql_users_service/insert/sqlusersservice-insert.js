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

// [START sqladmin_v1_sqlusersservice_insert]
'use strict';

const {SqlUsersServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlUsersServiceClient({fallback: 'rest'});

/**
 * Creates a new user in a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID of the project containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID, excluding the project ID. This is a caller-chosen identifier established when the instance was created.
 */
async function insert(projectId, instanceId) {
  try {
    const body = {
      name: 'example-user',
      password: 'example-password',
      host: '%',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.insert(request);
    console.log(`Operation ID: ${operation.name}`);
    console.log(`Status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS || err.code === 409) {
      console.error(`error: user already exists in project=${projectId} instance=${instanceId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: Cloud SQL instance not found in project=${projectId} instance=${instanceId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED || err.code === 403) {
      console.error(`error: permission denied in project=${projectId} instance=${instanceId}: ${err.message}`);
    } else {
      console.error(`error: failed to insert user in project=${projectId} instance=${instanceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1_sqlusersservice_insert]