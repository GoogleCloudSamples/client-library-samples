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

// [START sqladmin_v1_sqlinstancesservice_insert]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Creates a Cloud SQL instance in the specified project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The ID of the Cloud SQL instance to create. Must start with a lowercase letter and contain only lowercase letters, numbers, and hyphens.
 */
async function insert(projectId, instanceId) {
  try {
    const databaseInstance = {
      name: instanceId,
      region: 'us-central1',
      databaseVersion: 'MYSQL_8_0',
      settings: {
        tier: 'db-custom-1-3840',
      },
    };

    const request = {
      project: projectId,
      body: databaseInstance,
    };

    const [operation] = await client.insert(request);
    console.log(`Operation initiated: ${operation.name}`);
    console.log(`Instance status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: instance ${instanceId} already exists in project ${projectId}, region us-central1: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for instance ${instanceId} in project ${projectId}, region us-central1: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for instance ${instanceId} in project ${projectId}, region us-central1: ${err.message}`);
    } else {
      console.error(`error: insert failed for instance ${instanceId} in project ${projectId}, region us-central1 with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1_sqlinstancesservice_insert]